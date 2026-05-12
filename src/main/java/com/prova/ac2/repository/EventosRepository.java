package com.prova.ac2.repository;

import com.prova.ac2.model.Eventos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventosRepository extends JpaRepository<Eventos, Long> {

    List<Eventos> findByStatus(String status);

    List<Eventos> findByCategoria(String categoria);
 
    List<Eventos> findByOrganizador(String organizador);

    List<Eventos> findAbertosOrdenados();
}
