package uk.ac.rhul.teamproject.model;

/**
 * This class is for the confirmation of an order.
 */
public class ConfirmedOrder {
  private int orderId;
  private int customerId;
  private boolean isBeingHandled;
  private String addedItems;

  /**
   * ConfirmedOrder.
   */
  public ConfirmedOrder() {}

  /**
   * Constructor for ConfirmedOrder.
   *
   * @param orderId ID of an order
   * @param customerId ID of a customer
   * @param isBeingHandled boolean checking whether it is being handled
   * @param addedItems items added into order
   */
  public ConfirmedOrder(int orderId, int customerId, boolean isBeingHandled, String addedItems) {
    this.orderId = orderId;
    this.customerId = customerId;
    this.isBeingHandled = isBeingHandled;
    this.addedItems = addedItems;
  }

  public String getAddedItems() {
    return addedItems;
  }

  public void setAddedItems(String addedItems) {
    this.addedItems = addedItems;
  }

  private OrderStatus orderStatus;

  public boolean isBeingHandled() {
    return isBeingHandled;
  }

  public void setBeingHandled(boolean isBeingHandled) {
    this.isBeingHandled = isBeingHandled;
  }

  public int getOrderId() {
    return orderId;
  }

  public void setOrderId(int orderId) {
    this.orderId = orderId;
  }

  public int getCustomerId() {
    return customerId;
  }

  public void setCustomerId(int customerId) {
    this.customerId = customerId;
  }

  public OrderStatus getOrderStatus() {
    return orderStatus;
  }

  public void setOrderStatus(OrderStatus orderStatus) {
    this.orderStatus = orderStatus;
  }


}
