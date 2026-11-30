package hu.unideb.boardgamemanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import hu.unideb.boardgamemanager.dto.GameRequest;
import hu.unideb.boardgamemanager.dto.GameResponse;
import hu.unideb.boardgamemanager.entity.Game;
import hu.unideb.boardgamemanager.exception.ResourceNotFoundException;
import hu.unideb.boardgamemanager.repository.GameRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class GameServiceTest {

  @Mock
  private GameRepository gameRepository;

  @InjectMocks
  private GameService gameService;

  private Game game;
  private GameRequest request;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    game = new Game("Catan", "Classic", 3, 4, 90, "Strategy");
    game.setId(1L);
    request = new GameRequest("Catan", "Classic", 3, 4, 90, "Strategy");
  }

  @Test
  void getAllGames() {
    when(gameRepository.findAll()).thenReturn(List.of(game));
    List<GameResponse> result = gameService.getAllGames();
    assertEquals(1, result.size());
    assertEquals("Catan", result.get(0).name());
  }

  @Test
  void getGameByIdSuccess() {
    when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
    GameResponse result = gameService.getGameById(1L);
    assertEquals("Catan", result.name());
  }

  @Test
  void getGameByIdNotFound() {
    when(gameRepository.findById(1L)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> gameService.getGameById(1L));
  }

  @Test
  void createGameSuccess() {
    when(gameRepository.save(any(Game.class))).thenReturn(game);
    GameResponse result = gameService.createGame(request);
    assertEquals("Catan", result.name());
    verify(gameRepository).save(any(Game.class));
  }

  @Test
  void createGameInvalidPlayerCount() {
    GameRequest invalidRequest = new GameRequest("Invalid", "Desc", 5, 4, 60, "Party");
    assertThrows(IllegalArgumentException.class, () -> gameService.createGame(invalidRequest));
  }

  @Test
  void createGameMinPlayersNull() {
    when(gameRepository.save(any(Game.class))).thenReturn(game);
    GameRequest requestNull = new GameRequest("Catan", "Classic", null, 4, 90, "Strategy");
    GameResponse result = gameService.createGame(requestNull);
    assertEquals("Catan", result.name());
  }

  @Test
  void createGameMaxPlayersNull() {
    when(gameRepository.save(any(Game.class))).thenReturn(game);
    GameRequest requestNull = new GameRequest("Catan", "Classic", 3, null, 90, "Strategy");
    GameResponse result = gameService.createGame(requestNull);
    assertEquals("Catan", result.name());
  }

  @Test
  void updateGameSuccess() {
    when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
    when(gameRepository.save(any(Game.class))).thenReturn(game);
    GameResponse result = gameService.updateGame(1L, request);
    assertEquals("Catan", result.name());
    verify(gameRepository).save(any(Game.class));
  }

  @Test
  void updateGameInvalidPlayerCount() {
    GameRequest invalidRequest = new GameRequest("Invalid", "Desc", 5, 4, 60, "Party");
    assertThrows(IllegalArgumentException.class, () -> gameService.updateGame(1L, invalidRequest));
  }

  @Test
  void deleteGameSuccess() {
    when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
    gameService.deleteGame(1L);
    verify(gameRepository).delete(game);
  }
}
