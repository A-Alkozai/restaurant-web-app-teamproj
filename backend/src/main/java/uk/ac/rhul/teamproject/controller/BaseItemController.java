package uk.ac.rhul.teamproject.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import uk.ac.rhul.teamproject.model.BaseItem;
import uk.ac.rhul.teamproject.repository.BaseItemRepository;

/**
 * Base Item Controller implementing /getMenu endpoint.
 *
 * @author Jim Marris
 */

@RestController
@RequestMapping("/api/menu")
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
   * Handles the /addItem path to add new items to the menu.
   * 
   * @param item the item to be added to the menu
   * 
   * @return menu item just saved to database
   */
  @PostMapping
  public BaseItem addItem(@RequestBody BaseItem item) {
      return this.baseItemRepository.save(item);
  }

  /**
   * Handles the /getMenu path to return menu items.
   *
   * @return a {@link ResponseEntity} with the all {@link BaseItem} objects saved in the database,
   *         status 200 if the operation is successful
   */
  @GetMapping
  public ResponseEntity<List<BaseItem>> getMenu() {
    return ResponseEntity.ok(this.baseItemRepository.findAll());
  }

}
