
package hu.unideb.boardgame_manager.service;

import hu.unideb.boardgame_manager.entity.Game;
import hu.unideb.boardgame_manager.repository.GameRepository;
import hu.unideb.boardgame_manager.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Game not found with id: " + id
                ));
    }

    public Game createGame(Game game) {
        validatePlayerCount(game);
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, Game updatedGame) {
        validatePlayerCount(updatedGame);

        Game existingGame = getGameById(id);

        existingGame.setName(updatedGame.getName());
        existingGame.setDescription(updatedGame.getDescription());
        existingGame.setMinPlayers(updatedGame.getMinPlayers());
        existingGame.setMaxPlayers(updatedGame.getMaxPlayers());
        existingGame.setPlayTimeMinutes(updatedGame.getPlayTimeMinutes());
        existingGame.setCategory(updatedGame.getCategory());

        return gameRepository.save(existingGame);
    }

    public void deleteGame(Long id) {
        Game existingGame = getGameById(id);
        gameRepository.delete(existingGame);
    }

    private void validatePlayerCount(Game game) {
        if (game.getMinPlayers() != null
                && game.getMaxPlayers() != null
                && game.getMinPlayers() > game.getMaxPlayers()) {

            throw new IllegalArgumentException(
                    "A minimális játékosszám nem lehet nagyobb a maximális játékosszámnál."
            );
        }
    }
}
