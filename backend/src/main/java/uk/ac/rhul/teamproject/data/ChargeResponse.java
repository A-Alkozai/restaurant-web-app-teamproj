package uk.ac.rhul.teamproject.data;

import lombok.Data;

/**
 * Represents a response object for payment charge operations.
 */
@Data
public class ChargeResponse {
  private String clientSecret;
  private String status;

  /**
   * Constructs a new ChargeResponse with the specified client secret and status.
   *
   * @param clientSecret The Stripe client secret for payment processing
   * @param status The status of the payment operation
   */
  public ChargeResponse(String clientSecret, String status) {
    this.clientSecret = clientSecret;
    this.status = status;
  }
}
