package com.ESPE.product.repository;

import com.ESPE.product.entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Short> {

    List<Actor> findByLastNameContainingIgnoreCase(String lastName);
}
