package com.ESPE.product.controller;

import com.ESPE.product.entity.Actor;
import com.ESPE.product.service.ActorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Actor API", description = "Operaciones CRUD para actores de Sakila")
@RestController
@RequestMapping("/api/actores")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @Operation(summary = "Listar todos los actores")
    @GetMapping
    public List<Actor> listarActores() {
        return actorService.listarActores();
    }

    @Operation(summary = "Buscar un actor por id")
    @GetMapping("/{id}")
    public ResponseEntity<Actor> buscarPorId(@PathVariable Short id) {
        return ResponseEntity.ok(actorService.buscarPorId(id));
    }

    @Operation(summary = "Buscar actores por apellido")
    @GetMapping("/buscar")
    public List<Actor> buscarPorApellido(@RequestParam String apellido) {
        return actorService.buscarPorApellido(apellido);
    }

    @Operation(summary = "Crear un actor")
    @PostMapping
    public ResponseEntity<Actor> crearActor(@Valid @RequestBody Actor actor) {
        Actor nuevoActor = actorService.crearActor(actor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoActor);
    }

    @Operation(summary = "Actualizar un actor")
    @PutMapping("/{id}")
    public ResponseEntity<Actor> actualizarActor(
            @PathVariable Short id,
            @Valid @RequestBody Actor actor) {
        return ResponseEntity.ok(actorService.actualizarActor(id, actor));
    }

    @Operation(summary = "Eliminar un actor")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarActor(@PathVariable Short id) {
        actorService.eliminarActor(id);
        return ResponseEntity.noContent().build();
    }
}
