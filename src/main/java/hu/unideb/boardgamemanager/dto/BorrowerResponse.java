package hu.unideb.boardgamemanager.dto;

import hu.unideb.boardgamemanager.entity.Borrower;

/**
 * Response DTO for borrower information.
 *
 * @param id the unique identifier of the borrower
 * @param name the name of the borrower
 * @param email the email of the borrower
 * @param phone the phone number of the borrower
 */
public record BorrowerResponse(Long id, String name, String email, String phone) {

  /**
   * Creates a BorrowerResponse from a Borrower entity.
   *
   * @param borrower the borrower entity
   * @return the borrower response DTO
   */
  public static BorrowerResponse from(Borrower borrower) {
    return new BorrowerResponse(
        borrower.getId(), borrower.getName(), borrower.getEmail(), borrower.getPhone());
  }
}
