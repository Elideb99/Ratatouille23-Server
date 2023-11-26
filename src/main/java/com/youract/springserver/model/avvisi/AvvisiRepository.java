package com.youract.springserver.model.avvisi;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface AvvisiRepository extends CrudRepository<Avvisi,Integer>{

    Optional<Avvisi> findByTitoloAvvisi(String titoloAvvisi);
    Avvisi findByTitoloAvvisiEquals(String titoloAvvisi);
}
