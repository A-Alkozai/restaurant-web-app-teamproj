package uk.ac.rhul.teamproject.model;

import java.util.List;

/**
 * This class receives and updates menu items involved in a draft order
 *
 */
public class DraftOrder {
  private double totalPrice;
  private int id;
  private List<BaseItem> addedItems;
  private int storeId;
}
