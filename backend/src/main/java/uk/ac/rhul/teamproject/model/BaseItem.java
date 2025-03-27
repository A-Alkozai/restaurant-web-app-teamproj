package uk.ac.rhul.teamproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Table;
import java.util.Set;

/**
 * This class represents a menu item with associated properties such as dietary
 * and nutritional
 * information.
 */
@Entity
@Table(name = "base_item")
public class BaseItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
  private String name;
  private String description;
  private float price;
  @Column(name = "image_url")
  private String imageUrl;
  private int calories;
  private int protein;
  private int carbs;
  private int fat;
  @Column(name = "production_cost")
  private float productionCost;

  @ElementCollection(fetch = FetchType.EAGER)
  @JoinTable(name = "allergen", joinColumns = @JoinColumn(name = "baseitem_id"))
  @Column(name = "allergy", nullable = false)
  @Enumerated(EnumType.STRING)
  private Set<Allergen> allergies;

  @ElementCollection(fetch = FetchType.EAGER)
  @JoinTable(name = "dietary", joinColumns = @JoinColumn(name = "baseitem_id"))
  @Column(name = "dietary", nullable = false)
  @Enumerated(EnumType.STRING)
  private Set<Dietary> dietary;

  @Enumerated(EnumType.STRING)
  private Category category;

  public BaseItem() {
  }

  /**
   * A constructor with all variables initialised.
   *
   * @param id             An unique number to identify item
   * @param name           The name of the item
   * @param description    A brief description of the item
   * @param price          The cost to purchase the item
   * @param imageUrl       The url of the items image
   * @param calories       The number of calories in the item
   * @param protein        The amount of protein in grams
   * @param carbs          The amount of carbohydrates in grams
   * @param fat            The amount of fat in grams
   * @param allergies      Set of allergens present in the item
   * @param dietary        Set of dietary preferences for the item
   * @param category       Which type of course the item is, e.g. Starter, Main,
   *                       etc
   * @param productionCost Cost of the making of the product
   */
  public BaseItem(int id, String name, String description, float price, String imageUrl,
      boolean isVegan, boolean isGlutenFree, int calories, int protein, int carbs, int fat,
      Set<Allergen> allergies, Set<Dietary> dietary, Category category, float productionCost) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.price = price;
    this.imageUrl = imageUrl;
    this.calories = calories;
    this.protein = protein;
    this.carbs = carbs;
    this.fat = fat;
    this.allergies = allergies;
    this.dietary = dietary;
    this.category = category;
    this.productionCost = productionCost;
  }

  /**
   * Getters.
   */
  public int getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public String getDescription() {
    return this.description;
  }

  public float getPrice() {
    return this.price;
  }

  public String getImageUrl() {
    return this.imageUrl;
  }

  public int getCalories() {
    return this.calories;
  }

  public int getProtein() {
    return this.protein;
  }

  public int getCarbs() {
    return this.carbs;
  }

  public int getFat() {
    return this.fat;
  }

  public Set<Allergen> getAllergies() {
    return this.allergies;
  }

  public Set<Dietary> getDietary() {
    return this.dietary;
  }

  public Category getCategory() {
    return this.category;
  }

  public float getProductionCost() {
    return this.productionCost;
  }

  /**
   * Setters.
   */
  public void setId(int id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setPrice(float price) {
    this.price = price;
  }

  public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
  }

  public void setCalories(int calories) {
    this.calories = calories;
  }

  public void setProtein(int protein) {
    this.protein = protein;
  }

  public void setCarbs(int carbs) {
    this.carbs = carbs;
  }

  public void setFat(int fat) {
    this.fat = fat;
  }

  public void setAllergies(Set<Allergen> allergies) {
    this.allergies = allergies;
  }

  public void setDietary(Set<Dietary> dietary) {
    this.dietary = dietary;
  }

  public void setCategory(Category category) {
    this.category = category;
  }

  public void setProductionCost(float productionCost) {
    this.productionCost = productionCost;
  }
}
