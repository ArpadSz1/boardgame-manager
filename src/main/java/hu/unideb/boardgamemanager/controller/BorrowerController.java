package hu.unideb.boardgamemanager.controller;

import hu.unideb.boardgamemanager.dto.BorrowerRequest;
import hu.unideb.boardgamemanager.dto.BorrowerResponse;
import hu.unideb.boardgamemanager.service.BorrowerService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing borrowers.
 */
@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

  private final BorrowerService borrowerService;

  /**
   * Constructs a new BorrowerController.
   *
   * @param borrowerService the borrower service
   */
  public BorrowerController(BorrowerService borrowerService) {
    this.borrowerService = borrowerService;
  }

  /**
   * Retrieves all borrowers.
   *
   * @return list of all borrowers
   */
  @GetMapping
  public List<BorrowerResponse> getAllBorrowers() {
    return borrowerService.getAllBorrowers();
  }

  /**
   * Retrieves a borrower by ID.
   *
   * @param id the borrower ID
   * @return the borrower response
   */
  @GetMapping("/{id}")
  public BorrowerResponse getBorrowerById(@PathVariable Long id) {
    return borrowerService.getBorrowerById(id);
  }

  /**
   * Creates a new borrower.
   *
   * @param request the borrower request
   * @return the created borrower response
   */
  @PostMapping
  public ResponseEntity<BorrowerResponse> createBorrower(
      @Valid @RequestBody BorrowerRequest request) {
    BorrowerResponse createdBorrower = borrowerService.createBorrower(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(createdBorrower);
  }

  /**
   * Updates an existing borrower.
   *
   * @param id the borrower ID
   * @param request the borrower request
   * @return the updated borrower response
   */
  @PutMapping("/{id}")
  public BorrowerResponse updateBorrower(
      @PathVariable Long id, @Valid @RequestBody BorrowerRequest request) {
    return borrowerService.updateBorrower(id, request);
  }

  /**
   * Deletes a borrower.
   *
   * @param id the borrower ID
   * @return empty response with NO_CONTENT status
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBorrower(@PathVariable Long id) {
    borrowerService.deleteBorrower(id);

    return ResponseEntity.noContent().build();
  }
}
