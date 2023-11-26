package com.youract.springserver.model.conto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;


@Repository
public interface ContoRepository extends CrudRepository<Conto,Integer>{

    List<Conto> findAll();
    List<Conto> findByDataconto(String dataconto);



}
