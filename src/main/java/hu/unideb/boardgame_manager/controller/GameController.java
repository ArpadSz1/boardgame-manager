
package hu.unideb.boardgame_manager.controller;

import hu.unideb.boardgame_manager.dto.GameRequest;
import hu.unideb.boardgame_manager.dto.GameResponse;
import hu.unideb.boardgame_manager.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameResponse> getAllGames() {
        return gameService.getAllGames();
    }

    @GetMapping("/{id}")
    public GameResponse getGameById(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    @PostMapping
    public ResponseEntity<GameResponse> createGame(
            @Valid @RequestBody GameRequest request
    ) {
        GameResponse createdGame = gameService.createGame(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdGame);
    }

    @PutMapping("/{id}")
    public GameResponse updateGame(
            @PathVariable Long id,
            @Valid @RequestBody GameRequest request
    ) {
        return gameService.updateGame(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);

        return ResponseEntity.noContent().build();
    }
}
