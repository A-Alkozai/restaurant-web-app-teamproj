package uk.ac.rhul.teamproject.model;

import java.util.List;

/**
 * 
 * This class is for the confirmation of an order
 *
 */
public class ConfirmedOrder {
  private int orderId;
  private int customerId;
  private boolean isBeingHandled;
  private List<BaseItem> addedItems;
}
