package uk.ac.rhul.teamproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.data.CustomerAlertRequest;
import uk.ac.rhul.teamproject.data.WaiterAlertRequest;
import uk.ac.rhul.teamproject.model.Alert;
import uk.ac.rhul.teamproject.model.AlertSource;

/**
 * Alert Controller implementing alert-related endpoints.
 *
 * @author Jim Marris
 */
@RestController
@RequestMapping("/api/alerts")
public class AlertController {

  /**
   * Handles the /alerts/customer endpoint to create a new customer alert.
   *
   * @param request the request body containing the table number and message
   * @return a {@link ResponseEntity} containing the created {@link Alert}
   */
  @PostMapping("/customer")
  public ResponseEntity<Alert> createCustomerAlert(@RequestBody CustomerAlertRequest request) {
    Alert alert = new Alert(request.getTableNumber(), request.getMessage(), AlertSource.CUSTOMER);
    return ResponseEntity.ok(alert);
  }

  /**
   * Handles the /alerts/waiter endpoint to create a new waiter alert.
   *
   * @param request the request body containing the table number, message, and status
   * @return a {@link ResponseEntity} containing the created {@link Alert}
   */
  @PostMapping("/waiter")
  public ResponseEntity<Alert> createWaiterAlert(@RequestBody WaiterAlertRequest request) {
    Alert alert = new Alert(request.getTableNumber(), request.getMessage(), AlertSource.WAITER);
    if (request.getStatus() != null) {
      alert.setStatus(request.getStatus());
    }
    return ResponseEntity.ok(alert);
  }
}

