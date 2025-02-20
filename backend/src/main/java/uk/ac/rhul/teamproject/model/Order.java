package uk.ac.rhul.teamproject.model;

import java.util.HashMap;

/**
 * Represents an order.
 * An order contains information about the customer, table, ordered items and its current status.
 */
public class Order {
    private int orderId;
    private int customerId;
    private int tableId;
    private HashMap<Integer, Integer> orderItems;
    private OrderStatus orderStatus;

    /**
     * Constructs an empty Order object.
     */
    public Order() {}

    /**
     * Constructs a new Order with the specified details.
     *
     * @param orderId    The unique identifier for this order
     * @param customerId The unique identifier of the customer placing the order
     * @param tableId    The unique identifier of the table where the order is served
     * @param orderItems A map containing menu item IDs as keys and their ordered quantities as values
     */
    public Order(int orderId, int customerId, int tableId, HashMap<Integer, Integer> orderItems) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.tableId = tableId;
        this.orderItems = orderItems;
        this.orderStatus = OrderStatus.CONFIRMED;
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

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public HashMap<Integer, Integer> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(HashMap<Integer, Integer> orderItems) {
        this.orderItems = orderItems;
    }
}
