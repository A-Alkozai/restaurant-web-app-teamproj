package uk.ac.rhul.teamproject.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.rhul.teamproject.model.Order;
import uk.ac.rhul.teamproject.model.OrderStatus;

/**
 * OrderRepository implementing default CRUD functionality.
 *
 * @author Jim Marris
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
  List<Order> findByUserId(Long userId);

  List<Order> findByOrderStatus(OrderStatus status);

  List<Order> findByTableId(Long tableId);
}
