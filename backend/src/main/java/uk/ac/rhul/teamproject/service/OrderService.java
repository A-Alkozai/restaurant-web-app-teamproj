package uk.ac.rhul.teamproject.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.rhul.teamproject.model.BaseItem;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;

@Service
public class OrderService {

  @Autowired
  private BaseItemRepository baseItemRepository;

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
