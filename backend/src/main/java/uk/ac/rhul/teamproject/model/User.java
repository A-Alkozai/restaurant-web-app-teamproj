
package uk.ac.rhul.teamproject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * User class.
 */
@Entity
@Table(name = "app_user")
public class User implements UserDetails {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String firstname;
  private String lastname;
  private String username;
  private String password;

  @Enumerated(EnumType.STRING)
  private Role role;

  @OneToMany(mappedBy = "user")
  private List<Token> tokens;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return role.getAuthorities();
  }

  /**
   * Empty Constructor.
   */
  public User() {}

  /**
   * Constructor.
   *
   * @param id id
   * @param firstname firstname
   * @param lastname lastname
   * @param username username
   * @param password password
   * @param role role
   * @param tokens tokens
   */
  public User(Integer id, String firstname, String lastname, String username, String password,
      Role role, List<Token> tokens) {
    super();
    this.id = id;
    this.firstname = firstname;
    this.lastname = lastname;
    this.username = username;
    this.password = password;
    this.role = role;
    this.tokens = tokens;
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
    private Integer id;
    private String firstname;
    private String lastname;
    private String username;
    private String password;
    private Role role;
    private List<Token> tokens = new ArrayList<>();

    /**
     * Builds id.
     *
     * @param id id
     * @return Built id.
     */
    public Builder id(Integer id) {
      this.id = id;
      return this;
    }

    /**
     * Builds firstname.
     *
     * @param firstname firstname
     * @return Built firstname.
     */
    public Builder firstname(String firstname) {
      this.firstname = firstname;
      return this;
    }

    /**
     * Builds lastname.
     *
     * @param lastname lastname
     * @return Built lastname.
     */
    public Builder lastname(String lastname) {
      this.lastname = lastname;
      return this;
    }

    /**
     * Builds username.
     *
     * @param username username
     * @return Built username.
     */
    public Builder username(String username) {
      this.username = username;
      return this;
    }

    /**
     * Builds password.
     *
     * @param password password
     * @return Built password.
     */
    public Builder password(String password) {
      this.password = password;
      return this;
    }

    /**
     * Builds role.
     *
     * @param role role
     * @return Built role.
     */
    public Builder role(Role role) {
      this.role = role;
      return this;
    }

    /**
     * Builds tokens.
     *
     * @param tokens tokens
     * @return Built tokens.
     */
    public Builder tokens(List<Token> tokens) {
      this.tokens = tokens;
      return this;
    }

    /**
     * Built User.
     *
     * @return Built.
     */
    public User build() {
      return new User(id, firstname, lastname, username, password, role, tokens);
    }
  }

  @Override
  public String getPassword() {
    return password;
  }

  @Override
  public String getUsername() {
    return username;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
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

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public List<Token> getTokens() {
    return tokens;
  }

  public void setTokens(List<Token> tokens) {
    this.tokens = tokens;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

}
