package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEpisodio(@JsonAlias("Title") String epTitle,
                            @JsonAlias("Episode") Integer episode,
                            @JsonAlias("imdbRating") String epRating,
                            @JsonAlias("Released") String epReleased) {
}
