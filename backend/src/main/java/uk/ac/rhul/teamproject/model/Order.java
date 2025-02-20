package uk.ac.rhul.teamproject.model;

import java.util.HashMap;

/**
 * This class represents an order in the system.
 */
public class Order {
    private int orderId;
    private int customerId;
    private int tableId;
    private HashMap<Integer, Integer> orderItems;
    private OrderStatus orderStatus;

    /**
     * Order.
     */
    public Order() {}

    /**
     * Constructor for Order.
     *
     * @param orderId ID of an order
     * @param customerId ID of a customer
     * @param tableId ID of the table
     * @param orderItems Map of item IDs and their quantities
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
