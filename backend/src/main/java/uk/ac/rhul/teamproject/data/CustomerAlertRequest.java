package uk.ac.rhul.teamproject.data;

/**
 * Data class storing request model for customer alerts.
 *
 * @author Jim Marris
 */
public class CustomerAlertRequest {
  private int tableNumber;
  private String message = "Customer needs assistance";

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
}
