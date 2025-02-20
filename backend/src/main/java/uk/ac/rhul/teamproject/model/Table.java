package uk.ac.rhul.teamproject.model;

/**
 * This class will store data about the restaurants table.
 */
public class Table {
  
  private int id;
  private int seats;
  private int customerId;
  private boolean isOccupied;


  /**
   * Empty contructor.
   */
  public Table() {
  }

  /**
   * Constructor that will fully initialise the Table class.
   *
   * @param id The table number
   * @param seats The number of seats the table has
   * @param customerId The ID of the customer occupying the table
   * @param isOccupied Whether the table is occupied or not
   */
  public Table(int id, int seats, int customerId, boolean isOccupied) {
    this.id = id;
    this.seats = seats;
    this.customerId = customerId;
    this.isOccupied = isOccupied;
  }

  public int getId() {
    return this.id;
  }

  public int getSeats() {
    return this.seats;
  }

  public int getCustomerId() {
    return this.customerId;
  }

  public boolean isOccupied() {
    return this.isOccupied;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setSeats(int seats) {
    this.seats = seats;
  }

  public void setCustomerId(int customerId) {
    this.customerId = customerId;
  }

  public void setIsOccupied(boolean isOccupied) {
    this.isOccupied = isOccupied;
  }
}
