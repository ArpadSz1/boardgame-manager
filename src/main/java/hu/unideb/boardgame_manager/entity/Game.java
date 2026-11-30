package hu.unideb.boardgame_manager.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "games")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A társasjáték neve.")
    @Size(max = 120, message = "A név maximum 120 karakter lehet.")
    @Column(nullable = false, length = 120)
    private String name;

    @Size(max = 1000, message = "A leírás maximum 1000 karakter lehet.")
    @Column(length = 1000)
    private String description;

    @NotNull(message = "A minimális játékosszám megadása.")
    @Min(value = 1, message = "A minimális játékosszám legalább 1 kell legyen.")
    @Column(name = "min_players")
    private Integer minPlayers;

    @NotNull(message = "A maximális játékosszám megadása.")
    @Min(value = 1, message = "A maximális játékosszám legalább 1 kell legyen.")
    @Column(name = "max_players")
    private Integer maxPlayers;

    @NotNull(message = "A játékidő megadása.")
    @Min(value = 1, message = "A játékidő legalább 1 perc kell legyen.")
    @Column(name = "play_time_minutes")
    private Integer playTimeMinutes;

    @Size(max = 80, message = "A kategória maximum 80 karakter lehet.")
    @Column(length = 80)
    private String category;
}
