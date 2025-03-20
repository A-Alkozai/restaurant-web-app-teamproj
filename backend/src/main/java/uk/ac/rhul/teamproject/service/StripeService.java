package uk.ac.rhul.teamproject.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import jakarta.annotation.PostConstruct;
import uk.ac.rhul.teamproject.data.ChargeRequest;
import uk.ac.rhul.teamproject.exception.OrderNotFoundException;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.repository.OrderRepository;

@Service
public class StripeService {

  @Value("${STRIPE_SECRET_KEY}")
  private String secretKey;

  @Autowired
  private OrderRepository orderRepository;

  @Autowired
  private OrderService orderService;

  @PostConstruct
  public void init() {
    Stripe.apiKey = secretKey;
  }

  public PaymentIntent createPaymentIntent(ChargeRequest chargeRequest) throws StripeException {
    // Validate order exists
    Order order = orderRepository.findById(chargeRequest.getOrderId())
        .orElseThrow(() -> new OrderNotFoundException(chargeRequest.getOrderId()));

    // Create payment intent
    Map<String, Object> params = new HashMap<>();
    // Convert to pence and round to nearest integer
    long amount = Math.round(orderService.calculateOrderTotal(order) * 100);
    params.put("amount", amount);
    params.put("currency", chargeRequest.getCurrency().toString().toLowerCase());
    params.put("payment_method_types", new String[] {"card"});
    params.put("description", "Order #" + order.getId());

    try {
      return PaymentIntent.create(params);
    } catch (StripeException e) {
      System.out.println("Stripe Error: " + e.getMessage());
      throw e;
    }
  }

  public PaymentIntent confirmPayment(String paymentIntentId) throws StripeException {
    PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);
    return paymentIntent.confirm();
  }
}
