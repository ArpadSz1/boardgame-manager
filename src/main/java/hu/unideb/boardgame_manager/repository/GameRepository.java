package hu.unideb.boardgame_manager.repository;

import hu.unideb.boardgame_manager.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {

}
