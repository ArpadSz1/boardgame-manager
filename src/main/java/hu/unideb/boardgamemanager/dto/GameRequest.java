package hu.unideb.boardgamemanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request DTO for creating or updating a game.
 *
 * @param name the name of the game
 * @param description the description of the game
 * @param minPlayers the minimum number of players
 * @param maxPlayers the maximum number of players
 * @param playTimeMinutes the typical play time in minutes
 * @param category the category of the game
 */
public record GameRequest(
    @NotBlank(message = "A társasjáték neve kötelező.")
        @Size(max = 120, message = "A név maximum 120 karakter lehet.")
        String name,
    @Size(max = 1000, message = "A leírás maximum 1000 karakter lehet.") String description,
    @NotNull(message = "A minimális játékosszám megadása kötelező.")
        @Min(value = 1, message = "A minimális játékosszám legalább 1 kell legyen.")
        Integer minPlayers,
    @NotNull(message = "A maximális játékosszám megadása kötelező.")
        @Min(value = 1, message = "A maximális játékosszám legalább 1 kell legyen.")
        Integer maxPlayers,
    @NotNull(message = "A játékidő megadása kötelező.")
        @Min(value = 1, message = "A játékidő legalább 1 perc kell legyen.")
        Integer playTimeMinutes,
    @Size(max = 80, message = "A kategória maximum 80 karakter lehet.") String category) {}
