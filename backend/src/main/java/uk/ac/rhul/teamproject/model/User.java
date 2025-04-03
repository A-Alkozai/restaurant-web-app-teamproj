package uk.ac.rhul.teamproject.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * User class representing a user database record and additional functionality.
 *
 * @author Jim Marris, Jamie Cullen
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

  @JsonManagedReference
  @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
  private List<Token> tokens;

  @ElementCollection(fetch = FetchType.EAGER)
  @Enumerated(EnumType.STRING)
  private Set<Allergen> allergies;

  @ElementCollection(fetch = FetchType.EAGER)
  @Enumerated(EnumType.STRING)
  private Set<Dietary> dietary;

  @ElementCollection(fetch = FetchType.EAGER)
  private List<Integer> orders;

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
   * @param allergies allergies
   * @param dietary dietary
   * @param orders orders
   */
  public User(Integer id, String firstname, String lastname, String username, String password,
      Role role, List<Token> tokens, Set<Allergen> allergies, Set<Dietary> dietary,
      List<Integer> orders) {
    super();
    this.id = id;
    this.firstname = firstname;
    this.lastname = lastname;
    this.username = username;
    this.password = password;
    this.role = role;
    this.tokens = tokens;
    this.allergies = allergies;
    this.dietary = dietary;
    this.orders = orders;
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
    private Set<Allergen> allergies = new HashSet<>();
    private Set<Dietary> dietary = new HashSet<>();
    private List<Integer> orders = new ArrayList<>();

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
     * Builds allergies.
     *
     * @param allergies allergies
     * @return Built allergies.
     */
    public Builder allergies(Set<Allergen> allergies) {
      this.allergies = allergies;
      return this;
    }

    /**
     * Builds dietary.
     *
     * @param dietary dietary
     * @return Built dietary.
     */
    public Builder dietary(Set<Dietary> dietary) {
      this.dietary = dietary;
      return this;
    }

    /**
     * Builds orders.
     *
     * @param orders orders
     * @return Built orders.
     */
    public Builder orders(List<Integer> orders) {
      this.orders = orders;
      return this;
    }

    /**
     * Built User.
     *
     * @return Built.
     */
    public User build() {
      return new User(id, firstname, lastname, username, password, role, tokens, allergies, dietary,
          orders);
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

  public Set<Allergen> getAllergies() {
    return allergies;
  }

  public void setAllergies(Set<Allergen> allergies) {
    this.allergies = allergies;
  }

  public Set<Dietary> getDietary() {
    return dietary;
  }

  public void setDietary(Set<Dietary> dietary) {
    this.dietary = dietary;
  }

  public List<Integer> getOrders() {
    return orders;
  }

  public void setOrders(List<Integer> orders) {
    this.orders = orders;
  }

  public void addOrder(int orderId) {
    this.orders.add(orderId);
  }

  public void removeOrder(int orderId) {
    this.orders.remove(orderId);
  }

  public void addAllergy(Allergen allergy) {
    this.allergies.add(allergy);
  }

  public void removeAllergy(Allergen allergy) {
    this.allergies.remove(allergy);
  }

  public void addDietary(Dietary dietary) {
    this.dietary.add(dietary);
  }

  public void removeDietary(Dietary dietary) {
    this.dietary.remove(dietary);
  }

  public void clearOrders() {
    this.orders.clear();
  }

}
