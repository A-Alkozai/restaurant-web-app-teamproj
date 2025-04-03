package uk.ac.rhul.teamproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Set;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.model.Allergen;
import uk.ac.rhul.teamproject.model.Dietary;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.model.User;
import uk.ac.rhul.teamproject.repository.OrderRepository;
import uk.ac.rhul.teamproject.repository.UserRepository;
import uk.ac.rhul.teamproject.service.JwtService;

/**
 * CustomerController implemeting user related endpoints.
 *
 * @author Jim Marris
 */
@RestController
@RequestMapping("/api/customer")
@PreAuthorize("hasAnyRole('CUSTOMER', 'STAFF', 'ADMIN')")
public class CustomerController {

  private final UserRepository userRepository;
  private final JwtService jwtService;
  private final OrderRepository orderRepository;

  /**
   * Constructs a new CustomerController with repository and service classes from required objects.
   *
   * @param userRepository the repository class for users
   * @param jwtService the service class for tokens
   * @param orderRepository the repository class for orders
   */
  public CustomerController(UserRepository userRepository, JwtService jwtService,
      OrderRepository orderRepository) {
    this.userRepository = userRepository;
    this.jwtService = jwtService;
    this.orderRepository = orderRepository;
  }

  /**
   * Retrieves the profile information for the authenticated user.
   *
   * @param request HTTP request containing the authentication token
   * @return ResponseEntity containing the user's profile information
   * @throws UsernameNotFoundException if the user is not found
   */
  @GetMapping("/profile")
  public ResponseEntity<?> getProfile(HttpServletRequest request) {
    final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    final String jwt = authHeader.substring(7);
    final String username = jwtService.extractUsername(jwt);

    User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    return ResponseEntity.ok(user);
  }

  /**
   * Updates the allergies for the authenticated user.
   *
   * @param allergies Set of allergens to update for the user
   * @param request HTTP request containing the authentication token
   * @return ResponseEntity with status 200 if successful
   * @throws UsernameNotFoundException if the user is not found
   */
  @PutMapping("/allergies")
  public ResponseEntity<?> updateAllergies(@RequestBody Set<Allergen> allergies,
      HttpServletRequest request) {
    final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    final String jwt = authHeader.substring(7);
    final String username = jwtService.extractUsername(jwt);

    User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    user.setAllergies(allergies);
    userRepository.save(user);

    return ResponseEntity.ok().build();
  }

  /**
   * Updates the dietary preferences for the authenticated user.
   *
   * @param dietary Set of dietary preferences to update for the user
   * @param request HTTP request containing the authentication token
   * @return ResponseEntity with status 200 if successful
   * @throws UsernameNotFoundException if the user is not found
   */
  @PutMapping("/dietary")
  public ResponseEntity<?> updateDietary(@RequestBody Set<Dietary> dietary,
      HttpServletRequest request) {
    final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    final String jwt = authHeader.substring(7);
    final String username = jwtService.extractUsername(jwt);

    User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    user.setDietary(dietary);
    userRepository.save(user);

    return ResponseEntity.ok().build();
  }

  /**
   * Retrieves all orders for the authenticated user.
   *
   * @param request HTTP request containing the authentication token
   * @return ResponseEntity containing the user's orders
   * @throws UsernameNotFoundException if the user is not found
   */
  @GetMapping("/orders")
  public ResponseEntity<?> getUserOrders(HttpServletRequest request) {
    final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    final String jwt = authHeader.substring(7);
    final String username = jwtService.extractUsername(jwt);

    User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    List<Order> userOrders = orderRepository.findByUserId(user.getId().longValue());
    return ResponseEntity.ok(userOrders);
  }
}
