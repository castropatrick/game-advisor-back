package com.gameadvisor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final RawgService rawgService;
    private final GameService gameService;

    @Value("${rawg.api.key}")
    private String apiKey;

    public GameController(RawgService rawgService, GameService gameService) {
        this.rawgService = rawgService;
        this.gameService = gameService;
    }

    @GetMapping
    public GameResponse getRecommendation(@RequestParam String search) {
        RawgResponse response = rawgService.searchGames(apiKey, search, 1);
        RawgResponse.Game game = response.results().get(0);
        return gameService.evaluate(game);
    }
}