package uk.ac.rhul.teamproject.data;

import uk.ac.rhul.teamproject.model.AlertStatus;

/**
 * Data class storing request model for waiter alerts.
 *
 * @author Jim Marris
 */
public class WaiterAlertRequest {
  private int tableNumber;
  private String message;
  private AlertStatus status;

  public int getTableNumber() {
    return tableNumber;
  }

  public void setTableNumber(int tableNumber) {
    this.tableNumber = tableNumber;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public AlertStatus getStatus() {
    return status;
  }

  public void setStatus(AlertStatus status) {
    this.status = status;
  }
}
