package uk.ac.rhul.teamproject.model;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

/**
 * Role enum.
 */
public enum Role {

  CUSTOMER(Set.of()), STAFF(Set.of(Permission.STAFF_READ, Permission.STAFF_UPDATE)), ADMIN(
      Set.of(Permission.ADMIN_READ, Permission.ADMIN_UPDATE, Permission.ADMIN_CREATE,
          Permission.ADMIN_DELETE, Permission.STAFF_READ, Permission.STAFF_UPDATE));

  private final Set<Permission> permissions;

  private Role(Set<Permission> permissions) {
    this.permissions = permissions;
  }

  /**
   * Gets authorities.
   *
   * @return Authorities
   */
  public List<SimpleGrantedAuthority> getAuthorities() {
    var authorities = getPermissions().stream()
        .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
        .collect(Collectors.toList());
    authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
    return authorities;
  }

  public Set<Permission> getPermissions() {
    return permissions;
  }

}
