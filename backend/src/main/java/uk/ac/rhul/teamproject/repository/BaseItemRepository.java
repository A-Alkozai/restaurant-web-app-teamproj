package uk.ac.rhul.teamproject.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.rhul.teamproject.model.BaseItem;

/**
 * BaseItemRepository implementing default CRUD functionality.
 *
 * @author Jim Marris
 */
@Repository
public interface BaseItemRepository extends JpaRepository<BaseItem, Integer> {

  default List<BaseItem> getMenuItems() {
    return findAll();
  }
}

