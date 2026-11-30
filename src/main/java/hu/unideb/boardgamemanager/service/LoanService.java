package hu.unideb.boardgamemanager.service;

import hu.unideb.boardgamemanager.dto.LoanRequest;
import hu.unideb.boardgamemanager.dto.LoanResponse;
import hu.unideb.boardgamemanager.entity.Borrower;
import hu.unideb.boardgamemanager.entity.Game;
import hu.unideb.boardgamemanager.entity.Loan;
import hu.unideb.boardgamemanager.exception.ResourceAlreadyExistsException;
import hu.unideb.boardgamemanager.exception.ResourceNotFoundException;
import hu.unideb.boardgamemanager.repository.BorrowerRepository;
import hu.unideb.boardgamemanager.repository.GameRepository;
import hu.unideb.boardgamemanager.repository.LoanRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service class for managing loans.
 */
@Service
public class LoanService {

  private final LoanRepository loanRepository;
  private final GameRepository gameRepository;
  private final BorrowerRepository borrowerRepository;

  /**
   * Constructs a new LoanService.
   *
   * @param loanRepository the loan repository
   * @param gameRepository the game repository
   * @param borrowerRepository the borrower repository
   */
  public LoanService(
      LoanRepository loanRepository,
      GameRepository gameRepository,
      BorrowerRepository borrowerRepository) {
    this.loanRepository = loanRepository;
    this.gameRepository = gameRepository;
    this.borrowerRepository = borrowerRepository;
  }

  /**
   * Retrieves all loans.
   *
   * @return list of all loans
   */
  @Transactional(readOnly = true)
  public List<LoanResponse> getAllLoans() {
    return loanRepository.findAllByOrderByLoanDateDesc().stream().map(LoanResponse::from).toList();
  }

  /**
   * Retrieves a loan by ID.
   *
   * @param id the loan ID
   * @return the loan response
   */
  @Transactional(readOnly = true)
  public LoanResponse getLoanById(Long id) {
    Loan loan = findLoanById(id);

    return LoanResponse.from(loan);
  }

  /**
   * Creates a new loan.
   *
   * @param request the loan request
   * @return the created loan response
   */
  @Transactional
  public LoanResponse createLoan(LoanRequest request) {

    LocalDate loanDate = LocalDate.now();

    if (request.dueDate().isBefore(loanDate)) {
      throw new IllegalArgumentException(
          "A visszahozatali határidő nem lehet korábbi a kölcsönzés napjánál.");
    }

    Game game =
        gameRepository
            .findById(request.gameId())
            .orElseThrow(
                () -> new ResourceNotFoundException("Game not found with id: " + request.gameId()));

    Borrower borrower =
        borrowerRepository
            .findById(request.borrowerId())
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Borrower not found with id: " + request.borrowerId()));

    if (loanRepository.hasActiveLoanForGame(game.getId())) {
      throw new ResourceAlreadyExistsException("This game is currently on loan.");
    }

    Loan loan = new Loan(game, borrower, loanDate, request.dueDate());

    Loan savedLoan = loanRepository.save(loan);

    return LoanResponse.from(savedLoan);
  }

  /**
   * Marks a loan as returned.
   *
   * @param id the loan ID
   * @return the updated loan response
   */
  @Transactional
  public LoanResponse returnLoan(Long id) {
    Loan loan = findLoanById(id);

    if (loan.getReturnDate() != null) {
      throw new ResourceAlreadyExistsException("This loan has already been returned.");
    }

    loan.markReturned(LocalDate.now());

    Loan returnedLoan = loanRepository.save(loan);

    return LoanResponse.from(returnedLoan);
  }

  private Loan findLoanById(Long id) {
    return loanRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id: " + id));
  }
}
