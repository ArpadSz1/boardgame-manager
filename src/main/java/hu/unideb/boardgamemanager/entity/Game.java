package hu.unideb.boardgamemanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing a board game.
 */
@Entity
@Table(name = "games")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Game {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String name;

  @Column(length = 1000)
  private String description;

  @Column(name = "min_players")
  private Integer minPlayers;

  @Column(name = "max_players")
  private Integer maxPlayers;

  @Column(name = "play_time_minutes")
  private Integer playTimeMinutes;

  @Column(length = 80)
  private String category;

  /**
   * Constructs a new Game.
   *
   * @param name the name of the game
   * @param description the description of the game
   * @param minPlayers the minimum number of players
   * @param maxPlayers the maximum number of players
   * @param playTimeMinutes the typical play time in minutes
   * @param category the category of the game
   */
  public Game(
      String name,
      String description,
      Integer minPlayers,
      Integer maxPlayers,
      Integer playTimeMinutes,
      String category) {
    this.name = name;
    this.description = description;
    this.minPlayers = minPlayers;
    this.maxPlayers = maxPlayers;
    this.playTimeMinutes = playTimeMinutes;
    this.category = category;
  }
}
