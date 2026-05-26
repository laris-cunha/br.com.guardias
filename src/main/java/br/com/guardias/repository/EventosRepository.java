package br.com.guardias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.guardias.Model.EventosModel;

@Repository
public interface EventosRepository extends JpaRepository<EventosModel, Long> {
}