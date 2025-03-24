package uk.ac.rhul.teamproject.data;

/**
 * Login response that returns username and role.
 */
public class LoginResponse {
  private final String username;
  private final String role;

  public LoginResponse(String username, String role) {
    this.username = username;
    this.role = role;
  }

  public String getUsername() {
    return username;
  }

  public String getRole() {
    return role;
  }
}
