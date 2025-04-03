package uk.ac.rhul.teamproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.rhul.teamproject.model.Alert;
import uk.ac.rhul.teamproject.repository.AlertRepository;

/**
 * Service for managing alerts.
 */
@Service
public class AlertService {

  @Autowired
  private AlertRepository alertRepository;

  /**
   * Saves an alert to the database.
   *
   * @param alert the alert to save
   * @return the saved alert
   */
  public Alert saveAlert(Alert alert) {
    return alertRepository.save(alert);
  }

  /**
   * Retrieves all alerts from the database.
   *
   * @return a list of all alerts
   */
  public List<Alert> getAllAlerts() {
    return alertRepository.findAll();
  }

  /**
   * Deletes an alert from the database.
   *
   * @param id the ID of the alert to delete
   * @return true if the alert was deleted, false if it wasn't found
   */
  public boolean deleteAlert(Integer id) {
    if (alertRepository.existsById(id)) {
      alertRepository.deleteById(id);
      return true;
    }
    return false;
  }

  /**
   * Retrieves an alert by its ID.
   *
   * @param id the ID of the alert to retrieve
   * @return the alert, or null if not found
   */
  public Alert getAlertById(Integer id) {
    return alertRepository.findById(id).orElse(null);
  }
}
