package uk.ac.rhul.teamproject.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.model.OrderStatus;

/**
 * OrderRepository implementing default CRUD functionality.
 *
 * @author Jim Marris
 */
public interface OrderRepository extends JpaRepository<Order, Long> {
  List<Order> findByCustomerId(Long customerId);

  List<Order> findByOrderStatus(OrderStatus status);

  List<Order> findByTableId(Long tableId);
}
