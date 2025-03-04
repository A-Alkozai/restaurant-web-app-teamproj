package uk.ac.rhul.teamproject.model;

/**
 * enum of different role type including customer, staff and admin.
 */
public enum Role {
  CUSTOMER("ROLE_CUSTOMER"), STAFF("ROLE_STAFF"), ADMIN("ROLE_ADMIN");

  private final String authority;

  Role(String authority) {
    this.authority = authority;
  }

  public String getAuthority() {
    return authority;
  }
}
