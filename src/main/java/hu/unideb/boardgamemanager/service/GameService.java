package hu.unideb.boardgamemanager.service;

import hu.unideb.boardgamemanager.dto.GameRequest;
import hu.unideb.boardgamemanager.dto.GameResponse;
import hu.unideb.boardgamemanager.entity.Game;
import hu.unideb.boardgamemanager.exception.ResourceNotFoundException;
import hu.unideb.boardgamemanager.repository.GameRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Service class for managing board games.
 */
@Service
public class GameService {

  private final GameRepository gameRepository;

  /**
   * Constructs a new GameService.
   *
   * @param gameRepository the game repository
   */
  public GameService(GameRepository gameRepository) {
    this.gameRepository = gameRepository;
  }

  /**
   * Retrieves all games.
   *
   * @return list of all games
   */
  public List<GameResponse> getAllGames() {
    return gameRepository.findAll().stream().map(GameResponse::from).toList();
  }

  /**
   * Retrieves a game by ID.
   *
   * @param id the game ID
   * @return the game response
   */
  public GameResponse getGameById(Long id) {
    Game game = findGameById(id);

    return GameResponse.from(game);
  }

  /**
   * Creates a new game.
   *
   * @param request the game request
   * @return the created game response
   */
  public GameResponse createGame(GameRequest request) {
    validatePlayerCount(request);

    Game game =
        new Game(
            request.name(),
            request.description(),
            request.minPlayers(),
            request.maxPlayers(),
            request.playTimeMinutes(),
            request.category());

    Game savedGame = gameRepository.save(game);

    return GameResponse.from(savedGame);
  }

  /**
   * Updates an existing game.
   *
   * @param id the game ID
   * @param request the game request
   * @return the updated game response
   */
  public GameResponse updateGame(Long id, GameRequest request) {
    validatePlayerCount(request);

    Game existingGame = findGameById(id);

    existingGame.setName(request.name());
    existingGame.setDescription(request.description());
    existingGame.setMinPlayers(request.minPlayers());
    existingGame.setMaxPlayers(request.maxPlayers());
    existingGame.setPlayTimeMinutes(request.playTimeMinutes());
    existingGame.setCategory(request.category());

    Game updatedGame = gameRepository.save(existingGame);

    return GameResponse.from(updatedGame);
  }

  /**
   * Deletes a game.
   *
   * @param id the game ID
   */
  public void deleteGame(Long id) {
    Game existingGame = findGameById(id);

    gameRepository.delete(existingGame);
  }

  private Game findGameById(Long id) {
    return gameRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Game not found with id: " + id));
  }

  private void validatePlayerCount(GameRequest request) {
    if (request.minPlayers() != null
        && request.maxPlayers() != null
        && request.minPlayers() > request.maxPlayers()) {

      throw new IllegalArgumentException(
          "A minimális játékosszám nem lehet nagyobb a maximális játékosszámnál.");
    }
  }
}
