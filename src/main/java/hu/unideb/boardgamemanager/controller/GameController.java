package hu.unideb.boardgamemanager.controller;

import hu.unideb.boardgamemanager.dto.GameRequest;
import hu.unideb.boardgamemanager.dto.GameResponse;
import hu.unideb.boardgamemanager.service.GameService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing games.
 */
@RestController
@RequestMapping("/api/games")
public class GameController {

  private final GameService gameService;

  /**
   * Constructs a new GameController.
   *
   * @param gameService the game service
   */
  public GameController(GameService gameService) {
    this.gameService = gameService;
  }

  /**
   * Retrieves all games.
   *
   * @return list of all games
   */
  @GetMapping
  public List<GameResponse> getAllGames() {
    return gameService.getAllGames();
  }

  /**
   * Retrieves a game by ID.
   *
   * @param id the game ID
   * @return the game response
   */
  @GetMapping("/{id}")
  public GameResponse getGameById(@PathVariable Long id) {
    return gameService.getGameById(id);
  }

  /**
   * Creates a new game.
   *
   * @param request the game request
   * @return the created game response
   */
  @PostMapping
  public ResponseEntity<GameResponse> createGame(@Valid @RequestBody GameRequest request) {
    GameResponse createdGame = gameService.createGame(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(createdGame);
  }

  /**
   * Updates an existing game.
   *
   * @param id the game ID
   * @param request the game request
   * @return the updated game response
   */
  @PutMapping("/{id}")
  public GameResponse updateGame(@PathVariable Long id, @Valid @RequestBody GameRequest request) {
    return gameService.updateGame(id, request);
  }

  /**
   * Deletes a game.
   *
   * @param id the game ID
   * @return empty response with NO_CONTENT status
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
    gameService.deleteGame(id);

    return ResponseEntity.noContent().build();
  }
}
