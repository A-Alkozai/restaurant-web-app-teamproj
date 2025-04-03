package uk.ac.rhul.teamproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.data.CustomerAlertRequest;
import uk.ac.rhul.teamproject.data.WaiterAlertRequest;
import uk.ac.rhul.teamproject.model.Alert;
import uk.ac.rhul.teamproject.model.AlertSource;
import uk.ac.rhul.teamproject.service.AlertService;

import java.util.List;

/**
 * Alert Controller implementing alert-related endpoints.
 *
 * @author Jim Marris
 */
@RestController
@RequestMapping("/api/alerts")
public class AlertController {

  @Autowired
  private AlertService alertService;

  /**
   * Handles the /alerts/customer endpoint to create a new customer alert.
   *
   * @param request the request body containing the table number and message
   * @return a {@link ResponseEntity} containing the created {@link Alert}
   */
  @PostMapping("/customer")
  public ResponseEntity<Alert> createCustomerAlert(@RequestBody CustomerAlertRequest request) {
    Alert alert = new Alert(request.getTableNumber(), request.getMessage(), AlertSource.CUSTOMER);
    return ResponseEntity.ok(alertService.saveAlert(alert));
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
    return ResponseEntity.ok(alertService.saveAlert(alert));
  }

  /**
   * Retrieves all alerts in the system.
   *
   * @return a {@link ResponseEntity} containing a list of all {@link Alert} objects
   */
  @GetMapping("/getAlerts")
  public ResponseEntity<List<Alert>> getAllAlerts() {
    return ResponseEntity.ok(alertService.getAllAlerts());
  }
}

