package uk.ac.rhul.teamproject.data;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AuthResponse storing access and refresh tokens.
 */
public class AuthResponse {
  @JsonProperty("access_token")
  private String accessToken;
  @JsonProperty("refresh_token")
  private String refreshToken;
  @JsonProperty("userRole")
  private String userRole;

  /**
   * Empty constructor.
   */
  public AuthResponse() {
  }

  /**
   * Constructor.
   *
   * @param accessToken  accessToken.
   * @param refreshToken refreshToken.
   * @param role         role.
   */
  public AuthResponse(String accessToken, String refreshToken, String userRole) {
    super();
    this.accessToken = accessToken;
    this.refreshToken = refreshToken;
    this.userRole = userRole;
  }

  public String getUserRole() {
    return userRole;
  }

  public void setUserRole(String role) {
    this.userRole = role;
  }

  public String getAccessToken() {
    return accessToken;
  }

  public void setAccessToken(String accessToken) {
    this.accessToken = accessToken;
  }

  public String getRefreshToken() {
    return refreshToken;
  }

  public void setRefreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
  }

  /**
   * Builder.
   *
   * @return Built.
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Builder class.
   */
  public static class Builder {
    private String accessToken;
    private String refreshToken;
    private String userRole;

    /**
     * Builds accessToken.
     *
     * @param accessToken accessToken.
     * @return Built accessToken.
     */
    public Builder accessToken(String accessToken) {
      this.accessToken = accessToken;
      return this;
    }

    /**
     * Builds refreshToken.
     *
     * @param refreshToken refreshToken
     * @return Built refreshToken.
     */
    public Builder refreshToken(String refreshToken) {
      this.refreshToken = refreshToken;
      return this;
    }

    /**
     * Builds userRole.
     *
     * @param userRole userRole
     * @return Built userRole.
     */
    public Builder userRole(String userRole) {
      this.userRole = userRole;
      return this;
    }

    /**
     * Builds AuthResponse with the tokens.
     *
     * @return Built.
     */
    public AuthResponse build() {
      return new AuthResponse(accessToken, refreshToken, userRole);
    }
  }
}
