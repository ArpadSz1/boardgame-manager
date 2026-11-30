package hu.unideb.boardgame_manager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "borrowers")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Borrower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A név megadása kötelező.")
    @Size(max = 120, message = "A név maximum 120 karakter lehet.")
    @Column(nullable = false, length = 120)
    private String name;

    @NotBlank(message = "Az email cím megadása kötelező.")
    @Email(message = "Érvénytelen email cím.")
    @Size(max = 180, message = "Az email maximum 180 karakter lehet.")
    @Column(nullable = false, unique = true, length = 180)
    private String email;

    @Size(max = 30, message = "A telefonszám maximum 30 karakter lehet.")
    @Column(length = 30)
    private String phone;
}
