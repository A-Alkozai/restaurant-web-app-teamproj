
package uk.ac.rhul.teamproject.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Token class.
 */
@Entity
public class Token {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  public Integer id;

  @Column(unique = true)
  public String token;

  @Enumerated(EnumType.STRING)
  public TokenType tokenType = TokenType.BEARER;

  public boolean revoked;

  public boolean expired;

  @JsonBackReference
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  public User user;

  /**
   * Empty Constructor.
   */
  public Token() {}

  /**
   * Constructor.
   *
   * @param id id
   * @param token token
   * @param tokenType tokenType
   * @param revoked revoked
   * @param expired expired
   * @param user user
   */
  public Token(Integer id, String token, TokenType tokenType, boolean revoked, boolean expired,
      User user) {
    super();
    this.id = id;
    this.token = token;
    this.tokenType = tokenType;
    this.revoked = revoked;
    this.expired = expired;
    this.user = user;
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
    private String token;
    private TokenType tokenType = TokenType.BEARER;
    private boolean revoked = false;
    private boolean expired = false;
    private User user;

    /**
     * Builds id.
     *
     * @param id id.
     * @return Built id.
     */
    public Builder id(Integer id) {
      this.id = id;
      return this;
    }

    /**
     * Builds token.
     *
     * @param token token.
     * @return Built token.
     */
    public Builder token(String token) {
      this.token = token;
      return this;
    }

    /**
     * Builds tokenType.
     *
     * @param tokenType tokenType.
     * @return Built tokenType.
     */
    public Builder tokenType(TokenType tokenType) {
      this.tokenType = tokenType;
      return this;
    }

    /**
     * Builds revoked.
     *
     * @param revoked revoked.
     * @return Built revoked.
     */
    public Builder revoked(boolean revoked) {
      this.revoked = revoked;
      return this;
    }

    /**
     * Builds expired.
     *
     * @param expired expired.
     * @return Built expired.
     */
    public Builder expired(boolean expired) {
      this.expired = expired;
      return this;
    }

    /**
     * Builds user.
     *
     * @param user user.
     * @return Built user.
     */
    public Builder user(User user) {
      this.user = user;
      return this;
    }

    /**
     * Builds token.
     *
     * @return Built.
     */
    public Token build() {
      return new Token(id, token, tokenType, revoked, expired, user);
    }
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public TokenType getTokenType() {
    return tokenType;
  }

  public void setTokenType(TokenType tokenType) {
    this.tokenType = tokenType;
  }

  public boolean isRevoked() {
    return revoked;
  }

  public void setRevoked(boolean revoked) {
    this.revoked = revoked;
  }

  public boolean isExpired() {
    return expired;
  }

  public void setExpired(boolean expired) {
    this.expired = expired;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

}
