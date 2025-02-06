package uk.ac.rhul.teamproject.model;

import java.util.Set;

/**
  * This class is for the menu items.
  */
public class BaseItem {
  private int id;
  private String name;
  private String description;
  private float price;
  private String imageUrl;
  private Set<Allergy> allergies;
  private Set<Dietary> dietaries;
  private Category category;


  public BaseItem() {
  }

  /**
   * A constructor with all variables initialised.
   *
   * @param id An unique number to identify item
   * @param name The name of the item
   * @param description A brief description of the item
   * @param price The cost to purchase the item
   * @param imageUrl The url of the items image
   * @param allergies The ingredients in the item that people may be allergic to
   * @param dietaries The dietary requirements the item adheres to
   * @param category Which type of course the item is, e.g. Starter, Main, etc
   */
  public BaseItem(int id, String name, String description, float price, String imageUrl, 
      Set<Allergy> allergies, Set<Dietary> dietaries, Category category) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.price = price;
    this.imageUrl = imageUrl;
    this.allergies = allergies;
    this.dietaries = dietaries;
    this.category = category;
  }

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

  public Set<Allergy> getAllergy() {
    return this.allergies;
  }

  public Set<Dietary> getDiatary() {
    return this.dietaries;
  }

  public Category getCategory() {
    return this.category;
  }
 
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

  public void addAllergy(Allergy allergy) {
    this.allergies.add(allergy);
  }

  public void addDietary(Dietary dietary) {
    this.dietaries.add(dietary);
  }

  public void setCategory(Category category) {
    this.category = category;
  }
}