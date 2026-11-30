package hu.unideb.boardgamemanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request DTO for creating or updating a borrower.
 *
 * @param name the name of the borrower
 * @param email the email of the borrower
 * @param phone the phone number of the borrower
 */
public record BorrowerRequest(
    @NotBlank(message = "A név megadása kötelező.")
        @Size(max = 120, message = "A név maximum 120 karakter lehet.")
        String name,
    @NotBlank(message = "Az email cím megadása kötelező.")
        @Email(message = "Érvénytelen email cím.")
        @Size(max = 180, message = "Az email maximum 180 karakter lehet.")
        String email,
    @Size(max = 30, message = "A telefonszám maximum 30 karakter lehet.") String phone) {}
