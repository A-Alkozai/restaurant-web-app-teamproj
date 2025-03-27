package uk.ac.rhul.teamproject.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uk.ac.rhul.teamproject.data.AuthRequest;
import uk.ac.rhul.teamproject.data.AuthResponse;
import uk.ac.rhul.teamproject.data.RegisterRequest;
import uk.ac.rhul.teamproject.model.Role;
import uk.ac.rhul.teamproject.model.Token;
import uk.ac.rhul.teamproject.model.TokenType;
import uk.ac.rhul.teamproject.model.User;
import uk.ac.rhul.teamproject.repository.TokenRepository;
import uk.ac.rhul.teamproject.repository.UserRepository;

/**
 * AuthService class for storing registration and authentication methods.
 */
@Service
public class AuthService {
  /**
   * Constructor.
   *
   * @param repository            repository
   * @param tokenRepository       tokenRepository
   * @param passwordEncoder       passwordEncoder
   * @param jwtService            jwtService
   * @param authenticationManager authenticationManager
   */
  public AuthService(UserRepository repository, TokenRepository tokenRepository,
      PasswordEncoder passwordEncoder, JwtService jwtService,
      AuthenticationManager authenticationManager) {
    super();
    this.repository = repository;
    this.tokenRepository = tokenRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
    this.authenticationManager = authenticationManager;
  }

  @Autowired
  private final UserRepository repository;
  private final TokenRepository tokenRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  /**
   * Registration for customers.
   *
   * @param request The request to be proccessed.
   * @return whether or not it was processed.
   */
  public AuthResponse register(RegisterRequest request) {
    Role role = request.getRole();
    if (role == Role.ADMIN || role == Role.STAFF) {
      role = Role.CUSTOMER;
    }
    var user = User.builder().firstname(request.getFirstname()).lastname(request.getLastname())
        .username(request.getUsername()).password(passwordEncoder.encode(request.getPassword()))
        .role(Role.CUSTOMER).build();
    var savedUser = repository.save(user);
    var jwtToken = jwtService.generateToken(user);
    var refreshToken = jwtService.generateRefreshToken(user);
    saveUserToken(savedUser, jwtToken);
    return AuthResponse.builder().accessToken(jwtToken).refreshToken(refreshToken).build();
  }

  /**
   * Authenitication used for the login.
   *
   * @param request The request to be proccessed.
   * @return whether or not it was processed.
   */
  public AuthResponse authenticate(AuthRequest request) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
    var user = repository.findByUsername(request.getUsername()).orElseThrow();
    var jwtToken = jwtService.generateToken(user);
    var refreshToken = jwtService.generateRefreshToken(user);
    revokeAllUserTokens(user);
    saveUserToken(user, jwtToken);
    return AuthResponse.builder().accessToken(jwtToken).refreshToken(refreshToken).build();
  }

  private void saveUserToken(User user, String jwtToken) {
    var token = Token.builder().user(user).token(jwtToken).tokenType(TokenType.BEARER)
        .expired(false).revoked(false).build();
    tokenRepository.save(token);
  }

  private void revokeAllUserTokens(User user) {
    var validUserTokens = tokenRepository.findByUser_IdAndExpiredFalseAndRevokedFalse(user.getId());
    if (validUserTokens.isEmpty()) {
      return;
    }
    validUserTokens.forEach(token -> {
      token.setExpired(true);
      token.setRevoked(true);
    });
    tokenRepository.saveAll(validUserTokens);
  }

  /**
   * Refresh JWT token.
   *
   * @param request  The request to be proccessed.
   * @param response Will contain new access token or error status.
   * @throws IOException If output stream fails.
   */
  public void refreshToken(HttpServletRequest request, HttpServletResponse response)
      throws IOException {
    final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    final String refreshToken;
    final String username;
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      return;
    }
    refreshToken = authHeader.substring(7);
    username = jwtService.extractUsername(refreshToken);
    if (username != null) {
      var user = this.repository.findByUsername(username).orElseThrow();
      if (jwtService.isTokenValid(refreshToken, user)) {
        var accessToken = jwtService.generateToken(user);
        revokeAllUserTokens(user);
        saveUserToken(user, accessToken);
        var authResponse = AuthResponse.builder().accessToken(accessToken).refreshToken(refreshToken).build();
        new ObjectMapper().writeValue(response.getOutputStream(), authResponse);
      }
    }
  }

  /**
   * Register admin or staff.
   *
   * @param request The request to be proccessed.
   * @return whether or not it was processed.
   */
  public AuthResponse registerAdminOrStaff(RegisterRequest request) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null || !authentication.isAuthenticated()
        || authentication instanceof AnonymousAuthenticationToken) {
      throw new AccessDeniedException("Full authentication is required");
    }

    if (!(authentication.getPrincipal() instanceof User currentUser)) {
      throw new AccessDeniedException("Invalid authentication principal");
    }

    if (currentUser.getRole() != Role.ADMIN) {
      throw new AccessDeniedException("Insufficient privileges");
    }

    if (!Set.of(Role.ADMIN, Role.STAFF).contains(request.getRole())) {
      throw new IllegalArgumentException("Invalid role for this registration method");
    }
    var user = User.builder().firstname(request.getFirstname()).lastname(request.getLastname())
        .username(request.getUsername()).password(passwordEncoder.encode(request.getPassword()))
        .role(request.getRole()).build();

    var savedUser = repository.save(user);
    var jwtToken = jwtService.generateToken(user);
    var refreshToken = jwtService.generateRefreshToken(user);
    saveUserToken(savedUser, jwtToken);

    return AuthResponse.builder().accessToken(jwtToken).refreshToken(refreshToken).build();
  }

  public User getUserByEmail(String email) {
    return repository.findByUsername(email)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }
}
