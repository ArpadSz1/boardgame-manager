
package hu.unideb.boardgame_manager.controller;

import hu.unideb.boardgame_manager.entity.Game;
import hu.unideb.boardgame_manager.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }

    @GetMapping("/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    @PostMapping
    public ResponseEntity<Game> createGame(@Valid @RequestBody Game game) {
        Game createdGame = gameService.createGame(game);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdGame);
    }

    @PutMapping("/{id}")
    public Game updateGame(
            @PathVariable Long id,
            @Valid @RequestBody Game updatedGame
    ) {
        return gameService.updateGame(id, updatedGame);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);

        return ResponseEntity.noContent().build();
    }
}
