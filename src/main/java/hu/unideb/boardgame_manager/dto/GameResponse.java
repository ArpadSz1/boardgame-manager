package hu.unideb.boardgame_manager.dto;

import hu.unideb.boardgame_manager.entity.Game;

public record GameResponse(
        Long id,
        String name,
        String description,
        Integer minPlayers,
        Integer maxPlayers,
        Integer playTimeMinutes,
        String category
) {

    public static GameResponse from(Game game) {
        return new GameResponse(
                game.getId(),
                game.getName(),
                game.getDescription(),
                game.getMinPlayers(),
                game.getMaxPlayers(),
                game.getPlayTimeMinutes(),
                game.getCategory()
        );
    }
}
