package uk.ac.rhul.teamproject.data;

import lombok.Data;

@Data
public class ChargeRequest {

  public enum Currency {
    EUR, GBP, USD;
  }

  private String description;
  private int amount;
  private String currency;
  private String stripeToken;
  private Long orderId;
}
