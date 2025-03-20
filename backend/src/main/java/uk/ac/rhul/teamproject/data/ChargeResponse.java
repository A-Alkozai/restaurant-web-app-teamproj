package uk.ac.rhul.teamproject.data;

import lombok.Data;

@Data
public class ChargeResponse {
  private String clientSecret;
  private String status;

  public ChargeResponse(String clientSecret, String status) {
    this.clientSecret = clientSecret;
    this.status = status;
  }
}
