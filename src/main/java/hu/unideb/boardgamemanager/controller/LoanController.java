package hu.unideb.boardgamemanager.controller;

import hu.unideb.boardgamemanager.dto.LoanRequest;
import hu.unideb.boardgamemanager.dto.LoanResponse;
import hu.unideb.boardgamemanager.service.LoanService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing loans.
 */
@RestController
@RequestMapping("/api/loans")
public class LoanController {

  private final LoanService loanService;

  /**
   * Constructs a new LoanController.
   *
   * @param loanService the loan service
   */
  public LoanController(LoanService loanService) {
    this.loanService = loanService;
  }

  /**
   * Retrieves all loans.
   *
   * @return list of all loans
   */
  @GetMapping
  public List<LoanResponse> getAllLoans() {
    return loanService.getAllLoans();
  }

  /**
   * Retrieves a loan by ID.
   *
   * @param id the loan ID
   * @return the loan response
   */
  @GetMapping("/{id}")
  public LoanResponse getLoanById(@PathVariable Long id) {
    return loanService.getLoanById(id);
  }

  /**
   * Creates a new loan.
   *
   * @param request the loan request
   * @return the created loan response
   */
  @PostMapping
  public ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanRequest request) {
    LoanResponse createdLoan = loanService.createLoan(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(createdLoan);
  }

  /**
   * Marks a loan as returned.
   *
   * @param id the loan ID
   * @return the updated loan response
   */
  @PutMapping("/{id}/return")
  public LoanResponse returnLoan(@PathVariable Long id) {
    return loanService.returnLoan(id);
  }
}
