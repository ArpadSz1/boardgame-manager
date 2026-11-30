package hu.unideb.boardgamemanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing a borrower.
 */
@Entity
@Table(name = "borrowers")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Borrower {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String name;

  @Column(nullable = false, unique = true, length = 180)
  private String email;

  @Column(length = 30)
  private String phone;

  /**
   * Constructs a new Borrower.
   *
   * @param name the name of the borrower
   * @param email the email of the borrower
   * @param phone the phone number of the borrower
   */
  public Borrower(String name, String email, String phone) {
    this.name = name;
    this.email = email;
    this.phone = phone;
  }
}
