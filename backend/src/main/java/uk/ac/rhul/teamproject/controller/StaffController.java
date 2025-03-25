package uk.ac.rhul.teamproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for staff.
 */
@RestController
@RequestMapping("/api/staff")
@PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
public class StaffController {
  @GetMapping("/dashboard")
  public ResponseEntity<String> getDashboard() {
    return ResponseEntity.ok("Staff dashboard");
  }
}
