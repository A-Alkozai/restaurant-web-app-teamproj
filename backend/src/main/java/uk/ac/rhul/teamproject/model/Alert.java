package uk.ac.rhul.teamproject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Represents an alert item in the system from a customer or waiter.
 *
 * @author Jim Marris
 */
@Entity
@Table(name = "alerts")
public class Alert {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private int tableNumber;

  @Enumerated(EnumType.STRING)
  private AlertStatus status;

  @Enumerated(EnumType.STRING)
  private AlertSource source;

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
   * @param source The source of the alert (CUSTOMER, WAITER, or SYSTEM)
   */
  public Alert(int tableNumber, String description, AlertSource source) {
    this.status = AlertStatus.PENDING;
    this.createdAt = LocalDateTime.now();
    this.source = source;
    this.tableNumber = tableNumber;
    this.description = description;
  }

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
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

  public AlertSource getSource() {
    return source;
  }

  public void setSource(AlertSource source) {
    this.source = source;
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
