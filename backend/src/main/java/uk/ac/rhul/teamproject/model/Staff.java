package uk.ac.rhul.teamproject.model;

import java.util.HashMap;

/**
 * Represents each staff member, with their individual id and name, as well as checking the status
 * of an order.
 *
 * @author steven
 *
 */
public class Staff {
  private int id;
  private int name;
  private HashMap<Integer, Integer> orderTracker;

  /**
   * Constructs an empty Staff object.
   */
  public Staff() {}

  /**
   * Constructs a staff member with the specified id, name and orderTracker.
   *
   * @param id staff id
   * @param name staff name
   * @param orderTracker tracking the order and time
   */
  public Staff(int id, int name, HashMap<Integer, Integer> orderTracker) {
    this.id = id;
    this.name = name;
    this.orderTracker = orderTracker;
  }

  /**
   * Confirms the order by changing it's enum status.
   *
   * @param order order to be confirmed
   */
  public void confirmOrder(Order order) {
    if (order != null) {
      order.setOrderStatus(OrderStatus.CONFIRMED);
    } else {
      System.out.println("Order not found.");
    }
  }

  /**
   * Allows staff members to add/suggest an item to an order.
   *
   * @param order order to have item added to
   * @param item item to suggest to be added
   * @param quantity amount to add
   */
  public void suggestItem(Order order, BaseItem item, int quantity) {
    if (order != null && item != null) {
      order.addItem(item, quantity);
    } else {
      System.out.println("Invalid order or item.");
    }
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getName() {
    return name;
  }

  public void setName(int name) {
    this.name = name;
  }

  /**
   * Retrieves the time corresponding to an order.
   *
   * @param orderId order id that corresponding time to be found is needed
   * @return return corresponding time to orderId
   */
  public int getTime(int orderId) {
    return orderTracker.get(orderId);
  }

  public void setOrderTracker(HashMap<Integer, Integer> orderTracker) {
    this.orderTracker = orderTracker;
  }

}
