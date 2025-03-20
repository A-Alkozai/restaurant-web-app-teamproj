package uk.ac.rhul.teamproject.controller;

import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.data.ChargeRequest;
import uk.ac.rhul.teamproject.data.ChargeResponse;
import uk.ac.rhul.teamproject.service.StripeService;

/**
 * Checkout Controller implementing stripe payment endpoints.
 *
 * @author Jim Marris
 */
@RestController
@RequestMapping("/api/payment")
public class CheckoutController {

  @Autowired
  private StripeService stripeService;

  /**
   * Creates a payment intent for processing a payment through Stripe.
   *
   * @param chargeRequest The charge request containing payment details
   * @return ResponseEntity containing either a ChargeResponse with the client secret and status, or
   *         an error message if the creation fails
   */
  @PostMapping(value = "/createPaymentIntent", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<?> createPaymentIntent(@RequestBody ChargeRequest chargeRequest) {
    try {
      PaymentIntent intent = stripeService.createPaymentIntent(chargeRequest);
      ChargeResponse chargeResponse =
          new ChargeResponse(intent.getClientSecret(), intent.getStatus());
      return ResponseEntity.ok(chargeResponse);
    } catch (StripeException e) {
      ChargeResponse chargeResponse = new ChargeResponse(null, "Error: " + e.getMessage());
      return ResponseEntity.badRequest().body(chargeResponse);
    }
  }

  /**
   * Confirms a payment intent with Stripe using the provided payment intent ID.
   *
   * @param paymentIntentId The ID of the payment intent to confirm
   * @return ResponseEntity containing either a ChargeResponse with the payment intent ID and
   *         status, or an error message if the confirmation fails
   */
  @PostMapping("/confirmPayment/{paymentIntentId}")
  public ResponseEntity<?> confirmPayment(@PathVariable String paymentIntentId) {
    try {
      PaymentIntent intent = stripeService.confirmPayment(paymentIntentId);
      return ResponseEntity.ok(new ChargeResponse(intent.getId(), intent.getStatus()));
    } catch (StripeException e) {
      return ResponseEntity.badRequest().body(new ChargeResponse(null, "Error: " + e.getMessage()));
    }
  }
}
