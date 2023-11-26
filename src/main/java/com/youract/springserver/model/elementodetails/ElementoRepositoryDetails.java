package com.youract.springserver.model.elementodetails;


import ch.qos.logback.core.joran.sanity.Pair;
import com.youract.springserver.model.elemento.CategoriaPiatto;
import com.youract.springserver.model.elemento.Elemento;
import com.youract.springserver.model.elemento.ElementoRepository;
import com.youract.springserver.model.elementodetails.ElementoDetails;
import com.youract.springserver.model.menusup.MenuSup;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElementoRepositoryDetails extends CrudRepository<ElementoDetails, Integer> {


    List<ElementoDetails> findByTavoloEquals(String tavolo);

    List<ElementoDetails> findAll();

    List<ElementoDetails> findByIdElementod(int idElementod);

   @Query("SELECT DISTINCT e.tavolo FROM ElementoDetails e")
    List<String> findDistinctTavolo();








}
