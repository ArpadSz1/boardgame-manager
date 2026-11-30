package hu.unideb.boardgame_manager.service;

import hu.unideb.boardgame_manager.entity.Borrower;
import hu.unideb.boardgame_manager.exception.ResourceAlreadyExistsException;
import hu.unideb.boardgame_manager.exception.ResourceNotFoundException;
import hu.unideb.boardgame_manager.repository.BorrowerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class BorrowerService {

    private final BorrowerRepository borrowerRepository;

    public BorrowerService(BorrowerRepository borrowerRepository) {
        this.borrowerRepository = borrowerRepository;
    }

    public List<Borrower> getAllBorrowers() {
        return borrowerRepository.findAll();
    }

    public Borrower getBorrowerById(Long id) {
        return borrowerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Borrower not found with id: " + id
                ));
    }

    public Borrower createBorrower(Borrower borrower) {
        String email = normalizeEmail(borrower.getEmail());

        if (borrowerRepository.existsByEmail(email)) {
            throw new ResourceAlreadyExistsException(
                    "A borrower with this email already exists: " + email
            );
        }

        borrower.setEmail(email);

        return borrowerRepository.save(borrower);
    }

    public Borrower updateBorrower(Long id, Borrower updatedBorrower) {
        Borrower existingBorrower = getBorrowerById(id);

        String email = normalizeEmail(updatedBorrower.getEmail());

        if (borrowerRepository.existsByEmailAndIdNot(email, id)) {
            throw new ResourceAlreadyExistsException(
                    "A borrower with this email already exists: " + email
            );
        }

        existingBorrower.setName(updatedBorrower.getName());
        existingBorrower.setEmail(email);
        existingBorrower.setPhone(updatedBorrower.getPhone());

        return borrowerRepository.save(existingBorrower);
    }

    public void deleteBorrower(Long id) {
        Borrower existingBorrower = getBorrowerById(id);
        borrowerRepository.delete(existingBorrower);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
