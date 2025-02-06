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