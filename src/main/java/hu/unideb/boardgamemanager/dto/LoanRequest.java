package hu.unideb.boardgamemanager.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

/**
 * Request DTO for creating a new loan.
 *
 * @param gameId the identifier of the game to be borrowed
 * @param borrowerId the identifier of the borrower
 * @param dueDate the expected date of return
 */
public record LoanRequest(
    @NotNull(message = "A társasjáték azonosítójának megadása kötelező.")
        @Positive(message = "A társasjáték azonosítója pozitív szám kell legyen.")
        Long gameId,
    @NotNull(message = "A kölcsönző azonosítójának megadása kötelező.")
        @Positive(message = "A kölcsönző azonosítója pozitív szám kell legyen.")
        Long borrowerId,
    @NotNull(message = "A visszahozatali határidő megadása kötelező.") LocalDate dueDate) {}
