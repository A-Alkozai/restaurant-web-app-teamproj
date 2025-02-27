package uk.ac.rhul.teamproject.model;

import java.util.HashMap;

/**
 * Represents each staff member, with their individual id and name, as well as checking the status
 * of an order.
 *
 * @author steven
 *
 */
public class Staff {
  private int id;
  private int name;
  private HashMap<Integer, Integer> orderTracker;

}
