package com.ESPE.product.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Schema(description = "Entidad que representa un actor en la base de datos Sakila")
@Entity
@Table(name = "actor")
public class Actor {

    @Schema(description = "Identificador del actor", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "actor_id")
    private Short actorId;

    @Schema(description = "Nombre del actor", example = "PENELOPE")
    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(max = 45, message = "El nombre no puede superar 45 caracteres")
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @Schema(description = "Apellido del actor", example = "GUINESS")
    @NotBlank(message = "El apellido no puede estar vacio")
    @Size(max = 45, message = "El apellido no puede superar 45 caracteres")
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @Schema(description = "Fecha y hora de la ultima actualizacion", example = "2006-02-15T04:34:33")
    @Column(name = "last_update", nullable = false)
    private LocalDateTime lastUpdate;

    public Actor() {
    }

    public Short getActorId() {
        return actorId;
    }

    public void setActorId(Short actorId) {
        this.actorId = actorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
