package com.ESPE.product.service;

import com.ESPE.product.entity.Film;
import com.ESPE.product.repository.FilmRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> listarPeliculas() {
        return filmRepository.findAll();
    }

    public Film buscarPorId(Short id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una pelicula con id " + id));
    }

    public List<Film> buscarPorTitulo(String titulo) {
        return filmRepository.findByTitleContainingIgnoreCase(titulo);
    }
}
