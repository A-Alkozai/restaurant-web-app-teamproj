package uk.ac.rhul.teamproject.model;

import java.util.List;
import java.util.Set;

/**
 * This class stores Customer data.
 */
public class Customer {

  private int id;
  private int tableId;
  private String name;
  private List<Integer> orders;
  private Set<Allergen> allergies;
  private Set<Dietary> dietary;
  
  /**
   * Empty constructor for Customer class.
   */
  public Customer() {
  }

  /**
   * Constructor with 3 parameters: id, tableId, name.
   *
   * @param id Unique id of customer
   * @param tableId The id of the table customer is dining on
   * @param name The name of the customer
   */
  public Customer(int id, int tableId, String name) {
    this.id = id;
    this.tableId = tableId;
    this.name = name;
  }

  public int getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public int getTableId() {
    return this.tableId;
  }

  public List<Integer> getOrders() {
    return this.orders;
  }

  public Set<Allergen> getAllergies() {
    return this.allergies;
  }

  public Set<Dietary> getDietary() {
    return this.dietary;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setTableId(int tableId) {
    this.tableId = tableId;
  }

  public void addOrder(int orderId) {
    this.orders.add(orderId);
  }

  public void addAllergy(Allergen allergy) {
    this.allergies.add(allergy);
  }

  public void addDietary(Dietary dietary) {
    this.dietary.add(dietary);
  }

  public void removeOrder(int orderId) {
    this.orders.remove(orderId);
  }

  public void removeAllergy(Allergen allergy) {
    this.allergies.remove(allergy);
  }

  public void removeDietary(Dietary dietary) {
    this.dietary.remove(dietary);
  }

  public void clearOrders() {
    this.orders.clear();
  }

}
