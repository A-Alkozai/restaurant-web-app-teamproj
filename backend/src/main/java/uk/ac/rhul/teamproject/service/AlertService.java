package uk.ac.rhul.teamproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.rhul.teamproject.model.Alert;
import uk.ac.rhul.teamproject.repository.AlertRepository;

import java.util.List;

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
} 