package uk.ac.rhul.teamproject.model;

/**
 * Permission for users.
 */
public enum Permission {

  ADMIN_READ("admin:read"), ADMIN_UPDATE("admin:update"), ADMIN_CREATE(
      "admin:create"), ADMIN_DELETE("admin:delete"), STAFF_READ("management:read"), STAFF_UPDATE(
          "staff:update"), STAFF_CREATE("staff:create"), STAFF_DELETE("staff:delete");

  private final String permission;

  private Permission(String permission) {
    this.permission = permission;
  }

  public String getPermission() {
    return permission;
  }

}
