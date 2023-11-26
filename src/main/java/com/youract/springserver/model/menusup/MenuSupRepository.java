package com.youract.springserver.model.menusup;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenuSupRepository extends CrudRepository<MenuSup,Integer> {
    MenuSup findByIdMenu(int idMenu);

    MenuSup findByNomeMenu(String nomeMenu);


}
