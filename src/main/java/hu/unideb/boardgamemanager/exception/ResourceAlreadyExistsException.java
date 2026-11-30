package hu.unideb.boardgamemanager.exception;

/**
 * Exception thrown when a resource already exists.
 */
public class ResourceAlreadyExistsException extends RuntimeException {

  /**
   * Constructs a new ResourceAlreadyExistsException.
   *
   * @param message the error message
   */
  public ResourceAlreadyExistsException(String message) {
    super(message);
  }
}
