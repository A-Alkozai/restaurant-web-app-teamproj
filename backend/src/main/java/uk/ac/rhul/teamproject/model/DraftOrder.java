package uk.ac.rhul.teamproject.model;

/**
 * This class is for an order draft.
 */
public class DraftOrder {
  private double totalPrice;
  private int id;
  private String addedItems;
  private int storeId;

  /**
   * constructor.
   */
  public DraftOrder() {

  }

  /**
   * Constructor for DraftOrder.
   *
   * @param totalPrice the total price of the order
   * @param id order id
   * @param addedItems items added into the order
   * @param storeId id store
   */
  public DraftOrder(double totalPrice, int id, String addedItems, int storeId) {
    this.totalPrice = totalPrice;
    this.id = id;
    this.addedItems = addedItems;
    this.storeId = storeId;
  }

  public double getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(double totalPrice) {
    this.totalPrice = totalPrice;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getAddedItems() {
    return addedItems;
  }

  public void setAddedItems(String addedItems) {
    this.addedItems = addedItems;
  }

  public int getStoreId() {
    return storeId;
  }

  public void setStoreId(int storeId) {
    this.storeId = storeId;
  }
}
