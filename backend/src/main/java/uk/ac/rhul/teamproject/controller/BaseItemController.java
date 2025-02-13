package uk.ac.rhul.teamproject.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.model.BaseItem;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;

/**
 * Base Item Controller implementing /getMenu endpoint.
 *
 * @author Jim Marris
 */

@RestController
@RequestMapping("/api")
public class BaseItemController {

  private final BaseItemRepository baseItemRepository;

  /**
   * Constructs a new BaseItemController with repository classes from required objects.
   *
   * @param baseItemRepository the repository class for Items
   */
  public BaseItemController(BaseItemRepository baseItemRepository) {
    this.baseItemRepository = baseItemRepository;
  }

  /**
   * Handles the /getMenu path to return menu items.
   *
   * @return a {@link ResponseEntity} with the all {@link BaseItem} objects saved in the database,
   *         status 200 if the operation is successful
   */
  @GetMapping(value = "/getMenu")
  public ResponseEntity<List<BaseItem>> getMenu() {
    return ResponseEntity.ok(this.baseItemRepository.getMenuItems());
  }
}


