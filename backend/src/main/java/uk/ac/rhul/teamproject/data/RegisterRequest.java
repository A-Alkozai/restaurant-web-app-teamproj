package uk.ac.rhul.teamproject.data;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import uk.ac.rhul.teamproject.model.Role;

/**
 * Registration request that also checks if fields are valid.
 */
public class RegisterRequest {
  @NotBlank(message = "First name is required")
  @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
  private String firstname;
  @NotBlank(message = "Last name is required")
  @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
  private String lastname;
  @NotBlank(message = "Username is required")
  @Email(message = "Invalid email format")
  private String username;
  @NotBlank(message = "Password is required")
  @Size(min = 8, max = 20, message = "Password must be 8-20 characters")
  @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#&()–[{}]:;',?/*~$^+=<>]).{8,20}$",
      message = "Password must contain 1 uppercase, 1 lowercase, 1 number, and 1 special character")
  private String password;

  private Role role;

  /**
   * Empty constructor.
   */
  public RegisterRequest() {}

  /**
   * Constructor.
   *
   * @param firstname firstname.
   * @param lastname lastname.
   * @param username username.
   * @param password password.
   * @param role role.
   */
  public RegisterRequest(String firstname, String lastname, String username, String password,
      Role role) {
    super();
    this.firstname = firstname;
    this.lastname = lastname;
    this.username = username;
    this.password = password;
    this.role = role;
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
    private String firstname;
    private String lastname;
    private String username;
    private String password;
    private Role role;

    /**
     * Builds firstname.
     *
     * @param firstname firstname
     * @return Firstname built.
     */
    public Builder firstname(String firstname) {
      this.firstname = firstname;
      return this;
    }

    /**
     * Builds lastname.
     *
     * @param lastname lastname
     * @return Lastname built.
     */

    public Builder lastname(String lastname) {
      this.lastname = lastname;
      return this;
    }

    /**
     * Builds username.
     *
     * @param username username
     * @return Username built.
     */
    public Builder username(String username) {
      this.username = username;
      return this;
    }

    /**
     * Builds password.
     *
     * @param password password.
     * @return Password built.
     */
    public Builder password(String password) {
      this.password = password;
      return this;
    }

    /**
     * Builds role.
     *
     * @param role role.
     * @return Role built.
     */
    public Builder role(Role role) {
      this.role = role;
      return this;
    }

    /**
     * Builds request.
     *
     * @return Built request.
     */
    public RegisterRequest build() {
      return new RegisterRequest(firstname, lastname, username, password, role);
    }
  }

  public String getFirstname() {
    return firstname;
  }

  public void setFirstname(String firstname) {
    this.firstname = firstname;
  }

  public String getLastname() {
    return lastname;
  }

  public void setLastname(String lastname) {
    this.lastname = lastname;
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

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }
}
