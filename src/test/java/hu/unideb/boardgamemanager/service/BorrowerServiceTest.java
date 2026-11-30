package hu.unideb.boardgamemanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import hu.unideb.boardgamemanager.dto.BorrowerRequest;
import hu.unideb.boardgamemanager.dto.BorrowerResponse;
import hu.unideb.boardgamemanager.entity.Borrower;
import hu.unideb.boardgamemanager.exception.ResourceAlreadyExistsException;
import hu.unideb.boardgamemanager.exception.ResourceNotFoundException;
import hu.unideb.boardgamemanager.repository.BorrowerRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class BorrowerServiceTest {

  @Mock
  private BorrowerRepository borrowerRepository;

  @InjectMocks
  private BorrowerService borrowerService;

  private Borrower borrower;
  private BorrowerRequest request;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    borrower = new Borrower("John Doe", "john@example.com", "123456789");
    borrower.setId(1L);
    request = new BorrowerRequest("John Doe", "john@example.com", "123456789");
  }

  @Test
  void getAllBorrowers() {
    when(borrowerRepository.findAll()).thenReturn(List.of(borrower));
    List<BorrowerResponse> result = borrowerService.getAllBorrowers();
    assertEquals(1, result.size());
    assertEquals("John Doe", result.get(0).name());
    verify(borrowerRepository).findAll();
  }

  @Test
  void getBorrowerByIdSuccess() {
    when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));
    BorrowerResponse result = borrowerService.getBorrowerById(1L);
    assertEquals("John Doe", result.name());
    verify(borrowerRepository).findById(1L);
  }

  @Test
  void getBorrowerByIdNotFound() {
    when(borrowerRepository.findById(1L)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> borrowerService.getBorrowerById(1L));
  }

  @Test
  void createBorrowerSuccess() {
    when(borrowerRepository.existsByEmail("john@example.com")).thenReturn(false);
    when(borrowerRepository.save(any(Borrower.class))).thenReturn(borrower);

    BorrowerResponse result = borrowerService.createBorrower(request);

    assertEquals("John Doe", result.name());
    verify(borrowerRepository).existsByEmail("john@example.com");
    verify(borrowerRepository).save(any(Borrower.class));
  }

  @Test
  void createBorrowerAlreadyExists() {
    when(borrowerRepository.existsByEmail("john@example.com")).thenReturn(true);
    assertThrows(
        ResourceAlreadyExistsException.class, () -> borrowerService.createBorrower(request));
  }

  @Test
  void updateBorrowerSuccess() {
    when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));
    when(borrowerRepository.existsByEmailAndIdNot("john@example.com", 1L)).thenReturn(false);
    when(borrowerRepository.save(any(Borrower.class))).thenReturn(borrower);

    BorrowerResponse result = borrowerService.updateBorrower(1L, request);

    assertEquals("John Doe", result.name());
    verify(borrowerRepository).save(any(Borrower.class));
  }

  @Test
  void updateBorrowerEmailAlreadyExists() {
    when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));
    when(borrowerRepository.existsByEmailAndIdNot("john@example.com", 1L)).thenReturn(true);
    assertThrows(
        ResourceAlreadyExistsException.class, () -> borrowerService.updateBorrower(1L, request));
  }

  @Test
  void deleteBorrowerSuccess() {
    when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));
    borrowerService.deleteBorrower(1L);
    verify(borrowerRepository).delete(borrower);
  }
}
