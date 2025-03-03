package uk.ac.rhul.teamproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * This class stores Customer data.
 */
@Entity
@Table(name = "customer")
public class Customer {

  @Id
  private int id;

  @Column(name = "table_id")
  private int tableId;

  @Column(nullable = false)
  private String name;

  @Column(name = "email")
  private String email;

  @Column(name = "phone")
  private String phone;

  @ElementCollection
  @Enumerated(EnumType.STRING)
  private Set<Allergen> allergies;

  @ElementCollection
  @Enumerated(EnumType.STRING)
  private Set<Dietary> dietary;

  @ElementCollection
  private List<Integer> orders;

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
  public Customer(int id, int tableId, String name, String email, String phone) {
    this.id = id;
    this.tableId = tableId;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.orders = new ArrayList<>();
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
