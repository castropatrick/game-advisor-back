package com.gameadvisor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgResponse(List<Game> results) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Game(
            Long id,
            String name,
            Double rating,
            @JsonProperty("ratings_count")
            int ratingsCount,
            String released,
            @JsonProperty("background_image")
            String backgroundImage
    ) {}
}