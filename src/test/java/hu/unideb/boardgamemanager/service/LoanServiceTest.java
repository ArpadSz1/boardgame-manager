package hu.unideb.boardgamemanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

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
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LoanServiceTest {

  private final LoanRepository loanRepository = mock(LoanRepository.class);

  private final GameRepository gameRepository = mock(GameRepository.class);

  private final BorrowerRepository borrowerRepository = mock(BorrowerRepository.class);

  private final LoanService loanService =
      new LoanService(loanRepository, gameRepository, borrowerRepository);

  private Game game;
  private Borrower borrower;

  @BeforeEach
  void setUp() {
    game = new Game("Catan", "Strategy board game", 3, 4, 90, "Strategy");
    game.setId(10L);

    borrower = new Borrower("Test Borrower", "test@example.com", "+36301234567");
    borrower.setId(20L);
  }

  @Test
  void createLoanSuccessfully() {
    when(gameRepository.findById(10L)).thenReturn(Optional.of(game));

    when(borrowerRepository.findById(20L)).thenReturn(Optional.of(borrower));

    when(loanRepository.hasActiveLoanForGame(10L)).thenReturn(false);

    when(loanRepository.save(any(Loan.class))).thenAnswer(invocation -> invocation.getArgument(0));

    LoanRequest request = new LoanRequest(10L, 20L, LocalDate.now().plusDays(14));

    LoanResponse response = loanService.createLoan(request);

    assertEquals(10L, response.gameId());
    assertEquals(20L, response.borrowerId());
    assertEquals("Catan", response.gameName());
    assertFalse(response.returned());
    assertNull(response.returnDate());

    verify(loanRepository).save(any(Loan.class));
  }

  @Test
  void createLoanRejectsPastDueDate() {
    LoanRequest request = new LoanRequest(10L, 20L, LocalDate.now().minusDays(1));

    assertThrows(IllegalArgumentException.class, () -> loanService.createLoan(request));

    verifyNoInteractions(gameRepository, borrowerRepository, loanRepository);
  }

  @Test
  void createLoanRejectsNonExistingGame() {
    when(gameRepository.findById(999L)).thenReturn(Optional.empty());

    LoanRequest request = new LoanRequest(999L, 20L, LocalDate.now().plusDays(14));

    assertThrows(ResourceNotFoundException.class, () -> loanService.createLoan(request));
  }

  @Test
  void createLoanRejectsNonExistingBorrower() {
    when(gameRepository.findById(10L)).thenReturn(Optional.of(game));

    when(borrowerRepository.findById(999L)).thenReturn(Optional.empty());

    LoanRequest request = new LoanRequest(10L, 999L, LocalDate.now().plusDays(14));

    assertThrows(ResourceNotFoundException.class, () -> loanService.createLoan(request));
  }

  @Test
  void createLoanRejectsAlreadyBorrowedGame() {
    when(gameRepository.findById(10L)).thenReturn(Optional.of(game));

    when(borrowerRepository.findById(20L)).thenReturn(Optional.of(borrower));

    when(loanRepository.hasActiveLoanForGame(10L)).thenReturn(true);

    LoanRequest request = new LoanRequest(10L, 20L, LocalDate.now().plusDays(14));

    assertThrows(ResourceAlreadyExistsException.class, () -> loanService.createLoan(request));

    verify(loanRepository, never()).save(any(Loan.class));
  }

  @Test
  void getAllLoansReturnsLoanResponses() {
    Loan loan = new Loan(game, borrower, LocalDate.now(), LocalDate.now().plusDays(14));

    when(loanRepository.findAllByOrderByLoanDateDesc()).thenReturn(List.of(loan));

    List<LoanResponse> responses = loanService.getAllLoans();

    assertEquals(1, responses.size());
    assertEquals("Catan", responses.get(0).gameName());
    assertEquals("Test Borrower", responses.get(0).borrowerName());
  }

  @Test
  void getLoanByIdReturnsLoanResponse() {
    Loan loan = new Loan(game, borrower, LocalDate.now(), LocalDate.now().plusDays(14));

    when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

    LoanResponse response = loanService.getLoanById(1L);

    assertEquals("Catan", response.gameName());
    assertEquals(10L, response.gameId());
  }

  @Test
  void returnLoanSuccessfully() {
    Loan loan =
        new Loan(game, borrower, LocalDate.now().minusDays(2), LocalDate.now().plusDays(12));

    when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

    when(loanRepository.save(loan)).thenReturn(loan);

    LoanResponse response = loanService.returnLoan(1L);

    assertTrue(response.returned());
    assertEquals(LocalDate.now(), response.returnDate());

    verify(loanRepository).save(loan);
  }

  @Test
  void returnLoanRejectsAlreadyReturnedLoan() {
    Loan loan = new Loan(game, borrower, LocalDate.now().minusDays(5), LocalDate.now().plusDays(9));

    loan.markReturned(LocalDate.now().minusDays(1));

    when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

    assertThrows(ResourceAlreadyExistsException.class, () -> loanService.returnLoan(1L));

    verify(loanRepository, never()).save(loan);
  }

  @Test
  void getLoanByIdRejectsNonExistingLoan() {
    when(loanRepository.findById(999L)).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> loanService.getLoanById(999L));
  }
}
