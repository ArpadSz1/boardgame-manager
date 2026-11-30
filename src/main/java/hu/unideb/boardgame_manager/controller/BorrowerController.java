package hu.unideb.boardgame_manager.controller;

import hu.unideb.boardgame_manager.entity.Borrower;
import hu.unideb.boardgame_manager.service.BorrowerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

    private final BorrowerService borrowerService;

    public BorrowerController(BorrowerService borrowerService) {
        this.borrowerService = borrowerService;
    }

    @GetMapping
    public List<Borrower> getAllBorrowers() {
        return borrowerService.getAllBorrowers();
    }

    @GetMapping("/{id}")
    public Borrower getBorrowerById(@PathVariable Long id) {
        return borrowerService.getBorrowerById(id);
    }

    @PostMapping
    public ResponseEntity<Borrower> createBorrower(
            @Valid @RequestBody Borrower borrower
    ) {
        Borrower createdBorrower = borrowerService.createBorrower(borrower);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdBorrower);
    }

    @PutMapping("/{id}")
    public Borrower updateBorrower(
            @PathVariable Long id,
            @Valid @RequestBody Borrower updatedBorrower
    ) {
        return borrowerService.updateBorrower(id, updatedBorrower);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorrower(@PathVariable Long id) {
        borrowerService.deleteBorrower(id);

        return ResponseEntity.noContent().build();
    }
}
