package uk.ac.rhul.teamproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.data.AuthRequest;
import uk.ac.rhul.teamproject.data.AuthResponse;
import uk.ac.rhul.teamproject.data.RegisterRequest;
import uk.ac.rhul.teamproject.model.User;
import uk.ac.rhul.teamproject.service.AuthService;

/**
 * Authentication Controller that manages registration, login and refresh.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService service;

  /**
   * Constructor.
   *
   * @param service To be able to use the register, authenticate and refreshToken
   *                methods.
   */
  public AuthController(AuthService service) {
    super();
    this.service = service;
  }

  /**
   * Registration for customers.
   *
   * @param request To be proccessed.
   * @return Whether or not registration was successful.
   */
  @PostMapping("/register")
  public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.ok(service.register(request));
  }

  /**
   * To allows users to login.
   *
   * @param request To be proccessed.
   * @return Whether or not authenitcation was successful.
   */
  @PostMapping("/authenticate")
  public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
    AuthResponse response = service.authenticate(request);
    User user = service.getUserByEmail(request.getUsername());
    response.setUserRole(user.getRole().toString());

    return ResponseEntity.ok(response);
  }

  /**
   * Handles JWT token refresh requests.
   *
   * @param request  To be proccessed.
   * @param response Will contain new access token or error status.
   * @throws IOException If output stream fails.
   */
  @PostMapping("/refresh-token")
  public void refreshToken(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    service.refreshToken(request, response);
  }

  /**
   * To register admin and staff.
   *
   * @param request To be proccessed.
   * @return Whether or not registration was successful.
   */
  @PostMapping("/admin/register")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<AuthResponse> adminRegister(@Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.ok(service.registerAdminOrStaff(request));
  }

}
