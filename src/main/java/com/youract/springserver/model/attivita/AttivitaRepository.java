package com.youract.springserver.model.attivita;

import com.youract.springserver.model.dipendente.Dipendente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AttivitaRepository extends CrudRepository<Attivita, Integer> {

    Optional<Attivita> findByNomeAttivita(String nomeAttivita);
    Attivita findByNomeAttivitaEquals(String nomeAttivita);
}
