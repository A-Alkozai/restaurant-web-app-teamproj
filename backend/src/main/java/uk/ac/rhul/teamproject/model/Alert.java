package uk.ac.rhul.teamproject.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents an alert item.
 */
public class Alert {
  private UUID id;
  private int tableNumber;
  private AlertStatus status;
  private LocalDateTime createdAt;
  private String description;

  /**
   * Default constructor for Alert.
   */
  public Alert() {}

  /**
   * Constructor for creating a new alert.
   *
   * @param tableNumber The table number requesting service
   * @param description Additional details about the alert
   */
  public Alert(int tableNumber, String description) {
    this.id = UUID.randomUUID();
    this.status = AlertStatus.PENDING;
    this.createdAt = LocalDateTime.now();

    this.tableNumber = tableNumber;
    this.description = description;
  }

  // Getters and Setters
  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public int getTableNumber() {
    return tableNumber;
  }

  public void setTableNumber(int tableNumber) {
    this.tableNumber = tableNumber;
  }

  public AlertStatus getStatus() {
    return status;
  }

  public void setStatus(AlertStatus status) {
    this.status = status;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }
}
