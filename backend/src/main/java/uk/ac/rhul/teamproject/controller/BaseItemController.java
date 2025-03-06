package uk.ac.rhul.teamproject.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.model.Allergen;
import uk.ac.rhul.teamproject.model.BaseItem;
import uk.ac.rhul.teamproject.model.Category;
import uk.ac.rhul.teamproject.model.Dietary;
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
   * Handles getAllergens path to fetch array of allergens.
   *
   * @return array of allergens
   */
  @GetMapping("/allergens")
  public Allergen[] getAllergens() {
    return Allergen.values();
  }

  /**
   * Handles getCategories path to fetch array of categories.
   *
   * @return array of categories
   */
  @GetMapping("/categories")
  public Category[] getCategories() {
    return Category.values();
  }

  /**
   * Handles getDietaryPreferences path to fetch array of dietary prefrences.
   *
   * @return array of dietary prefrences
   */
  @GetMapping("/dietary")
  public Dietary[] getDietaryPrefrences() {
    return Dietary.values();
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
   * Updates an existing menu item.
   *
   * @param id the id of the item to be updated
   *
   * @param updatedItem the data being updated for the specified item
   * 
   * @return updated menu item
   */
  @PutMapping("/{id}")
  public ResponseEntity<BaseItem> updateItem(
      @PathVariable Integer id, @RequestBody BaseItem updatedItem) {
    return baseItemRepository.findById(id)
      .map(existingItem -> {
        existingItem.setName(updatedItem.getName());
        existingItem.setDescription(updatedItem.getDescription());
        existingItem.setPrice(updatedItem.getPrice());
        existingItem.setIsVegan(updatedItem.getIsVegan());
        existingItem.setIsGlutenFree(updatedItem.getIsGlutenFree());
        existingItem.setImageUrl(updatedItem.getImageUrl());
        existingItem.setCalories(updatedItem.getCalories());
        existingItem.setProtein(updatedItem.getProtein());
        existingItem.setCarbs(updatedItem.getCarbs());
        existingItem.setFat(updatedItem.getFat());
        existingItem.setAllergies(updatedItem.getAllergies());
        existingItem.setDietary(updatedItem.getDietary());
        existingItem.setCategory(updatedItem.getCategory());
        return ResponseEntity.ok(baseItemRepository.save(existingItem));
      })
      .orElse(ResponseEntity.notFound().build());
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

  /**
   * Deletes specific menu item from database.
   *
   * @param id id of item to be deleted
   * 
   * @return status code
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteItem(@PathVariable Integer id) {
    if (baseItemRepository.existsById(id)) {
      baseItemRepository.deleteById(id);
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.notFound().build();
  }

}
