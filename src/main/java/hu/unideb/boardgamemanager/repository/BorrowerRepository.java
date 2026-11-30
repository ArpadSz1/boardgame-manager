package hu.unideb.boardgamemanager.repository;

import hu.unideb.boardgamemanager.entity.Borrower;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Borrower entities.
 */
public interface BorrowerRepository extends JpaRepository<Borrower, Long> {

  /**
   * Checks if a borrower exists with the given email.
   *
   * @param email the email to check
   * @return true if exists, false otherwise
   */
  boolean existsByEmail(String email);

  /**
   * Checks if a borrower exists with the given email excluding a specific ID.
   *
   * @param email the email to check
   * @param id the ID to exclude
   * @return true if exists, false otherwise
   */
  boolean existsByEmailAndIdNot(String email, Long id);
}
