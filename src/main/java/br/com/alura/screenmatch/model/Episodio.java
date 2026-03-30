package br.com.alura.screenmatch.model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class Episodio {
    private Integer season;
    private String title;
    private Integer numEpisode;
    private Double rating;
    private LocalDate released;

    public Episodio(Integer seasonNumber, DadosEpisodio dadosEpisodio) {
        this.season = seasonNumber;
        this.title = dadosEpisodio.epTitle();
        this.numEpisode = dadosEpisodio.episode();

        try {
            this.rating = Double.valueOf(dadosEpisodio.epRating());
        } catch (NumberFormatException e) {
            this.rating = 0.0;
        }
        try {
            this.released = LocalDate.parse(dadosEpisodio.epReleased());
        }catch (DateTimeParseException e){
            this.released = null;
        }

    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getNumEpisode() {
        return numEpisode;
    }

    public void setNumEpisode(Integer numEpisode) {
        this.numEpisode = numEpisode;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public LocalDate getReleased() {
        return released;
    }

    public void setReleased(LocalDate released) {
        this.released = released;
    }


    @Override
    public String toString() {
        return "Episodio{" +
                "season=" + season +
                ", title='" + title + '\'' +
                ", numEpisode=" + numEpisode +
                ", rating=" + rating +
                ", released=" + released +
                '}';
    }
}
