package hu.unideb.boardgamemanager.service;

import hu.unideb.boardgamemanager.dto.BorrowerRequest;
import hu.unideb.boardgamemanager.dto.BorrowerResponse;
import hu.unideb.boardgamemanager.entity.Borrower;
import hu.unideb.boardgamemanager.exception.ResourceAlreadyExistsException;
import hu.unideb.boardgamemanager.exception.ResourceNotFoundException;
import hu.unideb.boardgamemanager.repository.BorrowerRepository;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

/**
 * Service class for managing borrowers.
 */
@Service
public class BorrowerService {

  private final BorrowerRepository borrowerRepository;

  /**
   * Constructs a new BorrowerService.
   *
   * @param borrowerRepository the borrower repository
   */
  public BorrowerService(BorrowerRepository borrowerRepository) {
    this.borrowerRepository = borrowerRepository;
  }

  /**
   * Retrieves all borrowers.
   *
   * @return list of all borrowers
   */
  public List<BorrowerResponse> getAllBorrowers() {
    return borrowerRepository.findAll().stream().map(BorrowerResponse::from).toList();
  }

  /**
   * Retrieves a borrower by ID.
   *
   * @param id the borrower ID
   * @return the borrower response
   */
  public BorrowerResponse getBorrowerById(Long id) {
    Borrower borrower = findBorrowerById(id);

    return BorrowerResponse.from(borrower);
  }

  /**
   * Creates a new borrower.
   *
   * @param request the borrower request
   * @return the created borrower response
   */
  public BorrowerResponse createBorrower(BorrowerRequest request) {
    String email = normalizeEmail(request.email());

    if (borrowerRepository.existsByEmail(email)) {
      throw new ResourceAlreadyExistsException(
          "A borrower with this email already exists: " + email);
    }

    Borrower borrower = new Borrower(request.name(), email, request.phone());

    Borrower savedBorrower = borrowerRepository.save(borrower);

    return BorrowerResponse.from(savedBorrower);
  }

  /**
   * Updates an existing borrower.
   *
   * @param id the borrower ID
   * @param request the borrower request
   * @return the updated borrower response
   */
  public BorrowerResponse updateBorrower(Long id, BorrowerRequest request) {
    Borrower existingBorrower = findBorrowerById(id);

    String email = normalizeEmail(request.email());

    if (borrowerRepository.existsByEmailAndIdNot(email, id)) {
      throw new ResourceAlreadyExistsException(
          "A borrower with this email already exists: " + email);
    }

    existingBorrower.setName(request.name());
    existingBorrower.setEmail(email);
    existingBorrower.setPhone(request.phone());

    Borrower updatedBorrower = borrowerRepository.save(existingBorrower);

    return BorrowerResponse.from(updatedBorrower);
  }

  /**
   * Deletes a borrower.
   *
   * @param id the borrower ID
   */
  public void deleteBorrower(Long id) {
    Borrower borrower = findBorrowerById(id);

    borrowerRepository.delete(borrower);
  }

  private Borrower findBorrowerById(Long id) {
    return borrowerRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
  }

  private String normalizeEmail(String email) {
    return email.trim().toLowerCase(Locale.ROOT);
  }
}
