package com.youract.springserver.model.dipendente;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface DipendenteRepository extends CrudRepository<Dipendente, Integer> {

    Dipendente findByEmailDipendenteEquals(String emailDipendente);
    Optional<Dipendente> findByEmailDipendente(String emailDipendente);

    Optional<Dipendente> findByEmailDipendenteAndPasswordDipendenteAndIncaricoDipendente(String emailDipendente,String passwordDipendente,String incaricoDipendente);


}
