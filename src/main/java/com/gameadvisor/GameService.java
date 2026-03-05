package com.gameadvisor;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class GameService {

    public GameResponse evaluate(RawgResponse.Game game) {
        double rating = game.rating();
        int ratingsCount = game.ratingsCount();
        String released = game.released();

        boolean isRecent = false;
        if (released != null) {
            LocalDate releaseDate = LocalDate.parse(released);
            isRecent = releaseDate.isAfter(LocalDate.now().minusYears(10));
        }

        String result;
        if (rating >= 4.5 && ratingsCount > 500 && isRecent) {
            result = "⭐⭐⭐ Altamente Recomendado! Nota %.1f com %d avaliações.".formatted(rating, ratingsCount);
        } else if (rating >= 3.5 && rating < 4.5) {
            result = "⭐⭐ Vale a pena! Nota %.1f, mas tem poucas avaliações ou é mais antigo.".formatted(rating);
        } else {
            result = "⭐ Melhor ver um filme... Nota %.1f com baixa popularidade.".formatted(rating);
        }

        return new GameResponse(result);
    }
}