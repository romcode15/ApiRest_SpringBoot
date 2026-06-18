package com.ESPE.product.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Entidad que representa una pelicula en la base de datos Sakila")
@Entity
@Table(name = "film")
public class Film {

    @Schema(description = "Identificador de la pelicula", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_id")
    private Short filmId;

    @Schema(description = "Titulo de la pelicula", example = "ACADEMY DINOSAUR")
    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Schema(description = "Descripcion de la pelicula", example = "A Epic Drama of a Feminist And a Mad Scientist")
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Schema(description = "Anio de estreno", example = "2006")
    @Column(name = "release_year")
    private Integer releaseYear;

    @Schema(description = "Identificador del idioma", example = "1")
    @Column(name = "language_id", nullable = false)
    private Short languageId;

    @Schema(description = "Identificador del idioma original", example = "null")
    @Column(name = "original_language_id")
    private Short originalLanguageId;

    @Schema(description = "Duracion del alquiler en dias", example = "6")
    @Column(name = "rental_duration", nullable = false)
    private Byte rentalDuration;

    @Schema(description = "Tarifa de alquiler", example = "0.99")
    @Column(name = "rental_rate", nullable = false, precision = 4, scale = 2)
    private BigDecimal rentalRate;

    @Schema(description = "Duracion de la pelicula en minutos", example = "86")
    @Column(name = "length")
    private Short length;

    @Schema(description = "Costo de reemplazo", example = "20.99")
    @Column(name = "replacement_cost", nullable = false, precision = 5, scale = 2)
    private BigDecimal replacementCost;

    @Schema(description = "Clasificacion de la pelicula", example = "PG")
    @Column(name = "rating", length = 10)
    private String rating;

    @Schema(description = "Fecha y hora de la ultima actualizacion", example = "2006-02-15T05:03:42")
    @Column(name = "last_update", nullable = false)
    private LocalDateTime lastUpdate;

    public Film() {
    }

    public Short getFilmId() {
        return filmId;
    }

    public void setFilmId(Short filmId) {
        this.filmId = filmId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Short getLanguageId() {
        return languageId;
    }

    public void setLanguageId(Short languageId) {
        this.languageId = languageId;
    }

    public Short getOriginalLanguageId() {
        return originalLanguageId;
    }

    public void setOriginalLanguageId(Short originalLanguageId) {
        this.originalLanguageId = originalLanguageId;
    }

    public Byte getRentalDuration() {
        return rentalDuration;
    }

    public void setRentalDuration(Byte rentalDuration) {
        this.rentalDuration = rentalDuration;
    }

    public BigDecimal getRentalRate() {
        return rentalRate;
    }

    public void setRentalRate(BigDecimal rentalRate) {
        this.rentalRate = rentalRate;
    }

    public Short getLength() {
        return length;
    }

    public void setLength(Short length) {
        this.length = length;
    }

    public BigDecimal getReplacementCost() {
        return replacementCost;
    }

    public void setReplacementCost(BigDecimal replacementCost) {
        this.replacementCost = replacementCost;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
