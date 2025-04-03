package uk.ac.rhul.teamproject.config;

import static org.springframework.security.config.Customizer.withDefaults;
import java.util.Arrays;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * CORS Security config so frontend can communicate with backend.
 */

@Configuration
@EnableWebSecurity
public class SecurityConfig {
  private final JwtAuthenticationFilter jwtAuthFilter;
  private final AuthenticationProvider authenticationProvider;
  private UserDetailsService userDetailsService;

  /**
   * Constructor.
   *
   * @param jwtAuthFilter To use the filter.
   * @param authenticationProvider To use the authenicationProvider,
   * @param userDetailsService To use the userDetailsService.
   */
  public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter,
      AuthenticationProvider authenticationProvider, UserDetailsService userDetailsService) {
    super();
    this.jwtAuthFilter = jwtAuthFilter;
    this.authenticationProvider = authenticationProvider;
    this.userDetailsService = userDetailsService;
  }

  /**
   * Role Hierarchy.
   *
   * @return A Hierarchy
   */
  @Bean
  public RoleHierarchy roleHierarchy() {
    return RoleHierarchyImpl.fromHierarchy("""
        ROLE_ADMIN > ROLE_STAFF
        ROLE_STAFF > ROLE_CUSTOMER
        """);
  }

  /**
   * Configures the security filter chain for the application.
   */
  // @Bean
  // public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
  //   http.csrf((csrf) -> csrf.disable()).cors(withDefaults()).authorizeHttpRequests(auth -> auth
  //       // Swagger UI endpoints
  //       .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
  //       // Public endpoints
  //       .requestMatchers("/api/auth/authenticate", "api/auth/register", "/api/menu/getMenu",
  //           "api/menu/allergens", "api/menu/dietary", "api/menu/categories")
  //       .permitAll()
  //       // Payment endpoints - allow authenticated users
  //       .requestMatchers("/api/payment/**").authenticated()
  //       // Admin endpoints
  //       .requestMatchers("/api/auth/admin/**", "/api/admin/**").hasRole("ADMIN")
  //       // Staff endpoints
  //       .requestMatchers("/api/staff/**", "api/menu/**").hasAnyRole("STAFF", "ADMIN")
  //       //Table endpoints
  //       .requestMatchers("/api/getTables").hasAnyRole("STAFF", "ADMIN")
  //       // Customer endpoints - including profile
  //       .requestMatchers("/api/customer/**").hasAnyRole("CUSTOMER", "STAFF", "ADMIN")
  //       .requestMatchers("/api/alerts/customer").hasAnyRole("CUSTOMER", "STAFF", "ADMIN")
  //       .requestMatchers("/api/alerts/waiter").hasAnyRole("STAFF", "ADMIN")
  //       .requestMatchers("/api/alerts").hasAnyRole("STAFF", "ADMIN")
  //       .anyRequest()
  //       .authenticated())
  //       .sessionManagement(
  //           session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
  //       .userDetailsService(userDetailsService).authenticationProvider(authenticationProvider)
  //       .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
  //   return http.build();
  // }

  /**
   * Configures the CORS settings for the application.
   */
  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOriginPatterns(Arrays.asList("*"));
    config.setAllowedHeaders(Arrays.asList("*"));
    config.setAllowedMethods(Arrays.asList("*"));
    config.setAllowCredentials(false);
    config.applyPermitDefaultValues();

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);

    return source;
  }

  /**
   * Configures the security filter chain for the application.
   */
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf((csrf) -> csrf.disable())
        .cors(withDefaults())
        .authorizeHttpRequests(auth -> auth
            // Temporarily permit all requests
            .anyRequest().permitAll())
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .userDetailsService(userDetailsService)
        .authenticationProvider(authenticationProvider)
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }
}
