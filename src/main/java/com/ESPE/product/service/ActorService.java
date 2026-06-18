package com.ESPE.product.service;

import com.ESPE.product.entity.Actor;
import com.ESPE.product.repository.ActorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> listarActores() {
        return actorRepository.findAll();
    }

    public Actor buscarPorId(Short id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe un actor con id " + id));
    }

    public List<Actor> buscarPorApellido(String apellido) {
        return actorRepository.findByLastNameContainingIgnoreCase(apellido);
    }

    public Actor crearActor(Actor actor) {
        actor.setActorId(null);
        actor.setLastUpdate(LocalDateTime.now());
        return actorRepository.save(actor);
    }

    public Actor actualizarActor(Short id, Actor actorActualizado) {
        Actor actorExistente = buscarPorId(id);
        actorExistente.setFirstName(actorActualizado.getFirstName());
        actorExistente.setLastName(actorActualizado.getLastName());
        actorExistente.setLastUpdate(LocalDateTime.now());
        return actorRepository.save(actorExistente);
    }

    public void eliminarActor(Short id) {
        Actor actorExistente = buscarPorId(id);
        actorRepository.delete(actorExistente);
    }
}
