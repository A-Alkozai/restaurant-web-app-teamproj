package uk.ac.rhul.teamproject.data;

/**
 * Represents a payment charge request containing details needed for processing a payment through
 * Stripe.
 */
public class ChargeRequest {

  /**
   * Currency enum representing different stripe accepted currencies.
   *
   */
  public enum Currency {
    EUR, GBP, USD;
  }

  private String description;
  private int amount;
  private Currency currency;
  private String stripeToken;
  private Long orderId;

  // Getters
  public String getDescription() {
    return description;
  }

  public int getAmount() {
    return amount;
  }

  public Currency getCurrency() {
    return currency;
  }

  public String getStripeToken() {
    return stripeToken;
  }

  public Long getOrderId() {
    return orderId;
  }

  // Setters
  public void setDescription(String description) {
    this.description = description;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public void setCurrency(Currency currency) {
    this.currency = currency;
  }

  public void setStripeToken(String stripeToken) {
    this.stripeToken = stripeToken;
  }

  public void setOrderId(Long orderId) {
    this.orderId = orderId;
  }
}
