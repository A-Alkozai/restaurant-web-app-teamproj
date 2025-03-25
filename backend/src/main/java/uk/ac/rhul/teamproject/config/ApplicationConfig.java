package uk.ac.rhul.teamproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import uk.ac.rhul.teamproject.repository.UserRepository;

/**
 * Application config for methods used throughout.
 */
@Configuration
public class ApplicationConfig {
  /**
   * Constructor.
   *
   * @param repository to interact with the database.
   */
  public ApplicationConfig(UserRepository repository) {
    super();
    this.repository = repository;
  }

  private final UserRepository repository;

  /**
   * To lookup users from the database.
   *
   * @return Custom UserDetailsService that fetches users from the repository
   */
  @Bean
  public UserDetailsService userDetailsService() {
    return username -> repository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  /**
   * Encrypts passwords.
   *
   * @return encrypted password.
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  /**
   * Sets up an authenticationProvider with the CustomUserDetailsService and the passwordEncoder.
   *
   * @return Configured DaoAuthenticationProvider.
   */
  @Bean
  public AuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
    authProvider.setUserDetailsService(userDetailsService());
    authProvider.setPasswordEncoder(passwordEncoder());
    return authProvider;
  }

  /**
   * Main entry point for authentication requests.
   *
   * @param config Authentication configuration provided.
   * @return AuthenticationManager.
   * @throws Exception if authentication manager cannot be retrieved.
   */
  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
      throws Exception {
    return config.getAuthenticationManager();
  }

}
