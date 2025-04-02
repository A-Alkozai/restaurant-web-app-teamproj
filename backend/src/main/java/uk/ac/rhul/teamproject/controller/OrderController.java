package uk.ac.rhul.teamproject.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.model.OrderStatus;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;
import uk.ac.rhul.teamproject.repository.OrderRepository;

/**
 * OrderController implemeting order management endpoints.
 *
 * @author Jim Marris
 */
@RestController
@RequestMapping("/api/order")
public class OrderController {

  @Autowired
  private OrderRepository orderRepository;

  @Autowired
  private BaseItemRepository baseItemRepository;

  /**
   * Validates an order before saving.
   *
   * @param order The order to validate
   * @return A string containing error message if invalid, null if valid
   */
  private String validateOrder(Order order) {
    if (order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
      return "Order must contain at least one item";
    }

    // Validate that all items exist in the database
    for (Integer itemId : order.getOrderItems().keySet()) {
      if (itemId == null) {
        return "Item ID cannot be null";
      }
      if (!baseItemRepository.existsById(itemId)) {
        return "Item with ID " + itemId + " does not exist";
      }
      Integer quantity = order.getOrderItems().get(itemId);
      if (quantity == null || quantity <= 0) {
        return "Item quantity must be greater than 0";
      }
    }

    // Validate customer ID and table ID
    if (order.getUserId() <= 0) {
      return "Invalid customer ID";
    }
    if (order.getTableId() <= 0) {
      return "Invalid table ID";
    }

    return null; // Order is valid
  }

  /**
   * Adds a new order to the database.
   *
   * @param order The order to be added
   * @return The saved order or validation error message
   */
  @PostMapping("/addOrder")
  public ResponseEntity<?> addOrder(@RequestBody Order order) {
    if (order.getOrderStatus() == null) {
      order.setOrderStatus(OrderStatus.CONFIRMED);
    }

    String validationError = validateOrder(order);
    if (validationError != null) {
      return ResponseEntity.badRequest().body(validationError);
    }

    Order savedOrder = orderRepository.save(order);
    return ResponseEntity.ok(savedOrder);
  }

  /**
   * Retrieves an order from the database by its ID.
   *
   * @param id The ID of the order to retrieve
   * @return The order if found, otherwise a 404 Not Found response
   */
  @GetMapping("/getOrder/{id}")
  public ResponseEntity<Order> getOrder(@PathVariable Long id) {
    return orderRepository.findById(id).map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  /**
   * Retrieves the timestamp when an order was placed.
   *
   * @param id The ID of the order
   * @return The order timestamp or 404 if order not found
   */
  @GetMapping("/getOrderTimestamp/{id}")
  public ResponseEntity<?> getOrderTimestamp(@PathVariable Long id) {
    return orderRepository.findById(id).map(order -> {
      long timestamp = order.getOrderTimestamp();
      return ResponseEntity.ok(timestamp);
    }).orElse(ResponseEntity.notFound().build());
  }

  /**
   * Updates an order in the database.
   *
   * @param id The ID of the order to update
   * @param orderDetails The updated order details
   * @return The updated order or validation error message
   */
  @PutMapping("/updateOrder/{id}")
  public ResponseEntity<?> updateOrder(@PathVariable Long id, @RequestBody Order orderDetails) {
    return orderRepository.findById(id).map(existingOrder -> {
      String validationError = validateOrder(orderDetails);
      if (validationError != null) {
        return ResponseEntity.badRequest().body(validationError);
      }

      existingOrder.setUserId(orderDetails.getUserId());
      existingOrder.setTableId(orderDetails.getTableId());
      existingOrder.setOrderItems(orderDetails.getOrderItems());
      existingOrder.setOrderStatus(orderDetails.getOrderStatus());
      existingOrder.setOrderTimestamp(orderDetails.getOrderTimestamp());
      Order updatedOrder = orderRepository.save(existingOrder);
      return ResponseEntity.ok(updatedOrder);
    }).orElse(ResponseEntity.notFound().build());
  }

  /**
   * Deletes an order from the database by its ID.
   *
   * @param id The ID of the order to delete
   * @return 200 OK if deleted successfully, 404 Not Found if order doesn't exist
   */
  @DeleteMapping("/deleteOrder/{id}")
  public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
    if (!orderRepository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }

    orderRepository.deleteById(id);
    return ResponseEntity.ok().build();
  }

  /**
   * Updates the status of an order.
   *
   * @param id The ID of the order to update
   * @param payload Map containing the new status to set
   * @return The updated order or error message
   */
  @PutMapping("/updateStatus/{id}")
  public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
      String status = payload.get("status");
      try {
          OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());

          return orderRepository.findById(id).map(existingOrder -> {
              existingOrder.setOrderStatus(orderStatus);
              Order updatedOrder = orderRepository.save(existingOrder);
              return ResponseEntity.ok(updatedOrder);
          }).orElse(ResponseEntity.notFound().build());
      } catch (IllegalArgumentException e) {
          return ResponseEntity.badRequest().body("Invalid order status: " + status);
      }
  }

  /**
   * Retrieves all orders for a specific customer.
   *
   * @param userId The ID of the user
   * @return List of orders for the user or empty list if none found
   */
  @GetMapping("/getOrdersByCustomer/{userId}")
  public ResponseEntity<?> getOrdersByCustomer(@PathVariable Long userId) {
    List<Order> userOrders = orderRepository.findByUserId(userId);
    return ResponseEntity.ok(userOrders);
  }

  /**
   * Retrieves all orders with a specific status.
   *
   * @param status The order status to filter by
   * @return List of orders with the specified status
   */
  @GetMapping("/getOrdersByStatus/{status}")
  public ResponseEntity<?> getOrdersByStatus(@PathVariable String status) {
    try {
      OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
      List<Order> orders = orderRepository.findByOrderStatus(orderStatus);
      return ResponseEntity.ok(orders);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body("Invalid order status: " + status);
    }
  }

  /**
   * Retrieves all orders for a specific table.
   *
   * @param tableId The ID of the table
   * @return List of orders for the specified table
   */
  @GetMapping("/getOrdersByTable/{tableId}")
  public ResponseEntity<?> getOrdersByTable(@PathVariable Long tableId) {
    List<Order> tableOrders = orderRepository.findByTableId(tableId);
    return ResponseEntity.ok(tableOrders);
  }

  /**
   * Retrieves all orders.
   *
   * @return List of all orders
   */
  @GetMapping("/getAllOrders")
  public ResponseEntity<?> getAllOrders() {
    List<Order> allOrders = orderRepository.findAll();
    return ResponseEntity.ok(allOrders);
  }
}
