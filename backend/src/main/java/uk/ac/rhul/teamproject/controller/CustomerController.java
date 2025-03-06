package uk.ac.rhul.teamproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for customers.
 */
@RestController
@RequestMapping("/api/customer")
public class CustomerController {
  @GetMapping("/profile")
  public ResponseEntity<String> getProfile() {
    return ResponseEntity.ok("Customer profile");
  }
}
