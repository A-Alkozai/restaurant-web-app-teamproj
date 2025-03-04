package uk.ac.rhul.teamproject.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.dto.RegistrationRequest;
import uk.ac.rhul.teamproject.model.Role;
import uk.ac.rhul.teamproject.model.User;
import uk.ac.rhul.teamproject.repository.UserRepository;

/**
 * Authentication controller class.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  /**
   * Authententication controller intialiser.
   *
   * @param userRepository Repository storing all users.
   * @param passwordEncoder Password encoder using the inbuilt one provided by springframework.
   */
  public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  /**
   * To register customers.
   *
   * @param request Stores the username and password.
   * @return returns an OK status code if registered succesfully or a bad request if the username
   *         already exists.
   */
  @PostMapping("/register")
  public ResponseEntity<?> registerCustomer(@RequestBody RegistrationRequest request) {
    return registerUser(request, Role.CUSTOMER, "Customer");
  }

  /**
   * To register staff.
   *
   * @param request Stores the username and password.
   * @return returns an OK status code if registered succesfully or a bad request if the username
   *         already exists.
   */
  @PostMapping("/admin/register-staff")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> registerStaff(@RequestBody RegistrationRequest request) {
    return registerUser(request, Role.STAFF, "Staff");
  }

  /**
   * To register admins.
   *
   * @param request Stores the username and password.
   * @return returns an OK status code if registered succesfully or a bad request if the username
   *         already exists.
   */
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

}
