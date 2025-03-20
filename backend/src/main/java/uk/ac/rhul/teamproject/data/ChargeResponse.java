package uk.ac.rhul.teamproject.data;

/**
 * Represents a response object for payment charge operations.
 */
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

  public String getClientSecret() {
    return clientSecret;
  }

  public void setClientSecret(String clientSecret) {
    this.clientSecret = clientSecret;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }
}
