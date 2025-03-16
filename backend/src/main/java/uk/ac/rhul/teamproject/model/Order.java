package uk.ac.rhul.teamproject.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;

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

  private int customerId;
  private int tableId;
  
  @Column(name = "order_timestamp")
  private long orderTimestamp;

  @ElementCollection
  @CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
  @MapKeyColumn(name = "item_id")
  @Column(name = "quantity")
  private Map<Integer, Integer> orderItems;

  @Enumerated(EnumType.STRING)
  private OrderStatus orderStatus;

  @Autowired
  private BaseItemRepository baseItemRepository;

  /**
   * Constructs an empty Order object.
   */
  public Order() {
    this.customerId = -1;
    this.tableId = -1;
    this.orderTimestamp = System.currentTimeMillis();
  }

  /**
   * Constructs a new Order with the specified details.
   *
   * @param id The unique identifier for this order
   * @param customerId The unique identifier of the customer placing the order
   * @param tableId The unique identifier of the table where the order is served
   * @param orderItems A map containing menu item IDs as keys and their ordered quantities as values
   */
  public Order(Long id, int customerId, int tableId, Map<Integer, Integer> orderItems) {
    this.id = id;
    this.customerId = customerId;
    this.tableId = tableId;
    this.orderItems = orderItems;
    this.orderStatus = OrderStatus.CONFIRMED;
    this.orderTimestamp = System.currentTimeMillis();
  }

  /**
   * Calculates the total price of the order by adding up all items and quantities.
   *
   * @return The total price of the order
   */
  public int CalculateTotal() {
    int total = 0;
    for (Map.Entry<Integer, Integer> entry : orderItems.entrySet()) {
      int itemId = entry.getKey();
      int quantity = entry.getValue();
      BaseItem item = baseItemRepository.findById(itemId)
          .orElseThrow(() -> new RuntimeException("Item not found: " + itemId));
      total += item.getPrice() * quantity;
    }
    return total;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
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
