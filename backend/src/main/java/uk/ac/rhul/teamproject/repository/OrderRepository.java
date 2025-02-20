package uk.ac.rhul.teamproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.teamproject.model.Order;

/**
 * OrderRepository implementing default CRUD functionality.
 *
 * @author Jim Marris
 */
public interface OrderRepository extends JpaRepository<Order, Long> {
} 