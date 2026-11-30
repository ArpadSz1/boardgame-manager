package hu.unideb.boardgame_manager.service;

import hu.unideb.boardgame_manager.dto.GameRequest;
import hu.unideb.boardgame_manager.dto.GameResponse;
import hu.unideb.boardgame_manager.entity.Game;
import hu.unideb.boardgame_manager.exception.ResourceNotFoundException;
import hu.unideb.boardgame_manager.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameResponse> getAllGames() {
        return gameRepository.findAll()
                .stream()
                .map(GameResponse::from)
                .toList();
    }

    public GameResponse getGameById(Long id) {
        Game game = findGameById(id);

        return GameResponse.from(game);
    }

    public GameResponse createGame(GameRequest request) {
        validatePlayerCount(request);

        Game game = new Game(
                request.name(),
                request.description(),
                request.minPlayers(),
                request.maxPlayers(),
                request.playTimeMinutes(),
                request.category()
        );

        Game savedGame = gameRepository.save(game);

        return GameResponse.from(savedGame);
    }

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

    public void deleteGame(Long id) {
        Game existingGame = findGameById(id);

        gameRepository.delete(existingGame);
    }

    private Game findGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Game not found with id: " + id
                ));
    }

    private void validatePlayerCount(GameRequest request) {
        if (request.minPlayers() != null
                && request.maxPlayers() != null
                && request.minPlayers() > request.maxPlayers()) {

            throw new IllegalArgumentException(
                    "A minimális játékosszám nem lehet nagyobb a maximális játékosszámnál."
            );
        }
    }
}
