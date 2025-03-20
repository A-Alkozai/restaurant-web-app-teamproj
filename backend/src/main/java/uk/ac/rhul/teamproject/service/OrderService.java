package uk.ac.rhul.teamproject.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.rhul.teamproject.model.BaseItem;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;

/**
 * Order Service class implemeting order cost calculation.
 *
 * @author Jim Marris
 */
@Service
public class OrderService {

  @Autowired
  private BaseItemRepository baseItemRepository;

  /**
   * Calculates the total price of an order by adding up the prices of each item multiplied by its
   * quantity.
   *
   * @param order The order object containing items and their quantities
   * @return The total price of the order as a float
   * @throws RuntimeException if any item in the order cannot be found in the repository
   */
  public float calculateOrderTotal(Order order) {
    float total = 0;
    for (Map.Entry<Integer, Integer> entry : order.getOrderItems().entrySet()) {
      int itemId = entry.getKey();
      int quantity = entry.getValue();
      BaseItem item = baseItemRepository.findById(itemId)
          .orElseThrow(() -> new RuntimeException("Item not found: " + itemId));
      total += item.getPrice() * quantity;
    }
    return total;
  }
}
