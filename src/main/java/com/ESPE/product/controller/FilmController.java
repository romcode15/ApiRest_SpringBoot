package com.ESPE.product.controller;

import com.ESPE.product.entity.Film;
import com.ESPE.product.service.FilmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Film API", description = "Consultas de peliculas de Sakila")
@RestController
@RequestMapping("/api/peliculas")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @Operation(summary = "Listar todas las peliculas")
    @GetMapping
    public List<Film> listarPeliculas() {
        return filmService.listarPeliculas();
    }

    @Operation(summary = "Buscar una pelicula por id")
    @GetMapping("/{id}")
    public ResponseEntity<Film> buscarPorId(@PathVariable Short id) {
        return ResponseEntity.ok(filmService.buscarPorId(id));
    }

    @Operation(summary = "Buscar peliculas por titulo")
    @GetMapping("/buscar")
    public List<Film> buscarPorTitulo(@RequestParam String titulo) {
        return filmService.buscarPorTitulo(titulo);
    }
}
