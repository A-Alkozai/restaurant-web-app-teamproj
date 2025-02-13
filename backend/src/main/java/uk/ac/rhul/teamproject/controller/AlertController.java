package uk.ac.rhul.teamproject.controller;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import uk.ac.rhul.teamproject.model.Alert;
import uk.ac.rhul.teamproject.model.AlertStatus;

/**
 * Alert Controller implementing alert-related endpoints.
 */
@RestController
@RequestMapping("/api")
public class AlertController {

  /**
   * Handles the /alerts/add endpoint to create a new alert.
   *
   * @param message the alert message describing the alert
   * @param tableNumber the table number associated with the alert
   * @param alertStatus an optional parameter representing the status of the alert
   * @return a {@link ResponseEntity} containing the created {@link Alert} object and a status code
   *         200 if successful
   * @throws ResponseStatusException if the provided alert status is invalid
   */
  @PostMapping("/alerts/add")
  public ResponseEntity<Alert> add(@RequestParam String message, @RequestParam int tableNumber,
      @RequestParam Optional<String> alertStatus) {
    Alert alert = new Alert(tableNumber, message);

    if (alertStatus.isPresent()) {
      try {
        alert.setStatus(AlertStatus.valueOf(alertStatus.get()));
      } catch (IllegalArgumentException e) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
            "Invalid alert status: " + alertStatus.get());
      }
    }
    return ResponseEntity.ok(alert);
  }
}

