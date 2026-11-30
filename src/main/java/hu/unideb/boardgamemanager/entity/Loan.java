package hu.unideb.boardgamemanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Entity representing a loan of a board game to a borrower.
 */
@Entity
@Table(name = "loans")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Loan {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "game_id", nullable = false)
  private Game game;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "borrower_id", nullable = false)
  private Borrower borrower;

  @Column(name = "loan_date", nullable = false)
  private LocalDate loanDate;

  @Column(name = "due_date", nullable = false)
  private LocalDate dueDate;

  @Column(name = "return_date")
  private LocalDate returnDate;

  /**
   * Constructs a new Loan.
   *
   * @param game the game being borrowed
   * @param borrower the borrower
   * @param loanDate the date the loan started
   * @param dueDate the date the game is due to be returned
   */
  public Loan(Game game, Borrower borrower, LocalDate loanDate, LocalDate dueDate) {
    this.game = game;
    this.borrower = borrower;
    this.loanDate = loanDate;
    this.dueDate = dueDate;
  }

  /**
   * Marks the loan as returned.
   *
   * @param returnDate the date the game was returned
   */
  public void markReturned(LocalDate returnDate) {
    this.returnDate = returnDate;
  }
}
