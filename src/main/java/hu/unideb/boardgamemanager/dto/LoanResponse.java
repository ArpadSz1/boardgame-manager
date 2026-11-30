package hu.unideb.boardgamemanager.dto;

import hu.unideb.boardgamemanager.entity.Loan;
import java.time.LocalDate;

/**
 * Response DTO for loan information.
 *
 * @param id the unique identifier of the loan
 * @param gameId the identifier of the borrowed game
 * @param gameName the name of the borrowed game
 * @param borrowerId the identifier of the borrower
 * @param borrowerName the name of the borrower
 * @param loanDate the date the loan started
 * @param dueDate the date the game is due to be returned
 * @param returnDate the actual date of return
 * @param returned whether the game has been returned
 */
public record LoanResponse(
    Long id,
    Long gameId,
    String gameName,
    Long borrowerId,
    String borrowerName,
    LocalDate loanDate,
    LocalDate dueDate,
    LocalDate returnDate,
    boolean returned) {

  /**
   * Creates a LoanResponse from a Loan entity.
   *
   * @param loan the loan entity
   * @return the loan response DTO
   */
  public static LoanResponse from(Loan loan) {
    return new LoanResponse(
        loan.getId(),
        loan.getGame().getId(),
        loan.getGame().getName(),
        loan.getBorrower().getId(),
        loan.getBorrower().getName(),
        loan.getLoanDate(),
        loan.getDueDate(),
        loan.getReturnDate(),
        loan.getReturnDate() != null);
  }
}
