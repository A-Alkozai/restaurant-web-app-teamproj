package uk.ac.rhul.teamproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for admins.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {
  @GetMapping("/users")
  public ResponseEntity<String> getUsers() {
    return ResponseEntity.ok("Admin users");
  }
}
