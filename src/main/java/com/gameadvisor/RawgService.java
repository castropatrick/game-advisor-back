package com.gameadvisor;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(
        url = "https://api.rawg.io/api",
        accept = "application/json"
)
public interface RawgService {

    @GetExchange("/games")
    RawgResponse searchGames(
            @RequestParam String key,
            @RequestParam String search,
            @RequestParam("page_size") int pageSize
    );
}