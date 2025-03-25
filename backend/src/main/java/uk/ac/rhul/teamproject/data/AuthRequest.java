package uk.ac.rhul.teamproject.data;

import jakarta.validation.constraints.NotBlank;

/**
 * Request for authentication used in login.
 */
public class AuthRequest {
  @NotBlank(message = "Username is required")
  private String username;
  @NotBlank(message = "Password is required")
  String password;

  /**
   * empty contructor.
   */
  public AuthRequest() {}

  /**
   * Constructor.
   *
   * @param username Username.
   * @param password Password.
   */
  public AuthRequest(String username, String password) {
    super();
    this.username = username;
    this.password = password;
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
    private String username;
    private String password;

    /**
     * Building username.
     *
     * @param username Username.
     * @return Built Username.
     */
    public Builder username(String username) {
      this.username = username;
      return this;
    }

    /**
     * Building password.
     *
     * @param password Password.
     * @return Built Password.
     */
    public Builder password(String password) {
      this.password = password;
      return this;
    }

    /**
     * Building request.
     *
     * @return AuthRequest.
     */
    public AuthRequest build() {
      return new AuthRequest(username, password);
    }
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
