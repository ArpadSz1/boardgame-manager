package hu.unideb.boardgamemanager.exception;

/**
 * Exception thrown when a resource is not found.
 */
public class ResourceNotFoundException extends RuntimeException {

  /**
   * Constructs a new ResourceNotFoundException.
   *
   * @param message the error message
   */
  public ResourceNotFoundException(String message) {
    super(message);
  }
}
