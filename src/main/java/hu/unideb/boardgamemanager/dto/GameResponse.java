package hu.unideb.boardgamemanager.dto;

import hu.unideb.boardgamemanager.entity.Game;

/**
 * Response DTO for board game information.
 *
 * @param id the unique identifier of the game
 * @param name the name of the game
 * @param description the description of the game
 * @param minPlayers the minimum number of players
 * @param maxPlayers the maximum number of players
 * @param playTimeMinutes the typical play time in minutes
 * @param category the category of the game
 */
public record GameResponse(
    Long id,
    String name,
    String description,
    Integer minPlayers,
    Integer maxPlayers,
    Integer playTimeMinutes,
    String category) {

  /**
   * Creates a GameResponse from a Game entity.
   *
   * @param game the game entity
   * @return the game response DTO
   */
  public static GameResponse from(Game game) {
    return new GameResponse(
        game.getId(),
        game.getName(),
        game.getDescription(),
        game.getMinPlayers(),
        game.getMaxPlayers(),
        game.getPlayTimeMinutes(),
        game.getCategory());
  }
}
