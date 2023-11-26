package com.youract.springserver.model.elemento;



import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElementoRepository extends CrudRepository<Elemento,Integer>{

  List<Elemento> findByCategoria(CategoriaPiatto categoria);
  Elemento findByNome(String nome);



}
