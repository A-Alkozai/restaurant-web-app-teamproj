package uk.ac.rhul.teamproject.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.util.Map;


/**
 * Represents an order. An order contains information about the customer, table, ordered items and
 * its current status.
 */

@Entity
@Table(name = "orders")
public class Order {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_id_seq")
  @SequenceGenerator(name = "order_id_seq", sequenceName = "order_id_seq", allocationSize = 1)
  private Long id;

  private int userId;
  private int tableId;

  @Column(name = "order_timestamp")
  private long orderTimestamp;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
  @MapKeyColumn(name = "item_id")
  @Column(name = "quantity")
  private Map<Integer, Integer> orderItems;

  @Enumerated(EnumType.STRING)
  private OrderStatus orderStatus;

  /**
   * Constructs an empty Order object.
   */
  public Order() {
    this.userId = -1;
    this.tableId = -1;
    this.orderTimestamp = System.currentTimeMillis() / 1000;
  }

  /**
   * Constructs a new Order with the specified details.
   *
   * @param id The unique identifier for this order
   * @param userId The unique identifier of the user placing the order
   * @param tableId The unique identifier of the table where the order is served
   * @param orderItems A map containing menu item IDs as keys and their ordered quantities as values
   */
  public Order(Long id, int userId, int tableId, Map<Integer, Integer> orderItems) {
    this.id = id;
    this.userId = userId;
    this.tableId = tableId;
    this.orderItems = orderItems;
    this.orderStatus = OrderStatus.CONFIRMED;
    this.orderTimestamp = System.currentTimeMillis() / 1000;
  }

  /**
   * Method for the addition of an item to Order.
   *
   * @param item BaseItem to be added
   * @param quantity amount of an item added
   */
  public void addItem(BaseItem item, int quantity) {
    if (item != null) {
      int itemId = item.getId();
      orderItems.put(itemId, orderItems.getOrDefault(itemId, 0) + quantity);
    } else {
      System.out.println("Invalid order or item.");
    }
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public int getUserId() {
    return userId;
  }

  public void setUserId(int userId) {
    this.userId = userId;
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

  public Map<Integer, Integer> getOrderItems() {
    return orderItems;
  }

  public void setOrderItems(Map<Integer, Integer> orderItems) {
    this.orderItems = orderItems;
  }

  public long getOrderTimestamp() {
    return orderTimestamp;
  }

  public void setOrderTimestamp(long orderTimestamp) {
    this.orderTimestamp = orderTimestamp;
  }
}
