package hu.unideb.boardgamemanager.repository;

import hu.unideb.boardgamemanager.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Game entities.
 */
public interface GameRepository extends JpaRepository<Game, Long> {}
