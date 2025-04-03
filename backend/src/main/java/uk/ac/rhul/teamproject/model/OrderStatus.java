package uk.ac.rhul.teamproject.model;

/**
 * This enum is for tracking the status of an order.
 */
public enum OrderStatus {
  AWAITING_CONFIRMATION, CONFIRMED, PREPARING, READY, SERVED, CANCELLED, REMOVED;
}
