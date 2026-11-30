package hu.unideb.boardgamemanager.repository;

import hu.unideb.boardgamemanager.entity.Loan;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repository interface for Loan entities.
 */
public interface LoanRepository extends JpaRepository<Loan, Long> {

  /**
   * Checks if a game has an active loan (not returned).
   *
   * @param gameId the game ID
   * @return true if an active loan exists, false otherwise
   */
  @Query(
      """
      SELECT CASE WHEN COUNT(l) > 0 THEN true ELSE false END
      FROM Loan l
      WHERE l.game.id = :gameId AND l.returnDate IS NULL
      """)
  boolean hasActiveLoanForGame(@Param("gameId") Long gameId);

  /**
   * Finds all loans ordered by loan date descending.
   *
   * @return list of loans
   */
  List<Loan> findAllByOrderByLoanDateDesc();
}
