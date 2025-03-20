package uk.ac.rhul.teamproject.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception for Item Not Found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ItemNotFoundException extends RuntimeException {
  public ItemNotFoundException(Long id) {
    super("Could not find item with specified id: " + id);
  }
}
