package uk.ac.rhul.teamproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import uk.ac.rhul.teamproject.model.Role;
import uk.ac.rhul.teamproject.model.User;
import uk.ac.rhul.teamproject.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @PostMapping("/register")
  public ResponseEntity<?> registerCustomer(@RequestBody RegistrationRequest request) {
    return registerUser(request, Role.CUSTOMER, "Customer");
  }

  @PostMapping("/admin/register-staff")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> registerStaff(@RequestBody RegistrationRequest request) {
    return registerUser(request, Role.STAFF, "Staff");
  }

  @PostMapping("/admin/register-admin")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> registerAdmin(@RequestBody RegistrationRequest request) {
    return registerUser(request, Role.ADMIN, "Admin");
  }

  private ResponseEntity<?> registerUser(RegistrationRequest request, Role role, String roleName) {
    if (userRepository.existsByUsername(request.username())) {
      return ResponseEntity.badRequest().body("Username already exists");
    }

    User user = new User();
    user.setUsername(request.username());
    user.setPassword(passwordEncoder.encode(request.password()));
    user.setRole(role);
    userRepository.save(user);

    return ResponseEntity.ok(roleName + " registered successfully");
  }


  public record RegistrationRequest(String username, String password) {
  }
}
