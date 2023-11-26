package com.youract.springserver.model.menusup;


import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.avvisi.Avvisi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class MenuSupDao {

    @Autowired
    private MenuSupRepository menuSupRepository;


    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public MenuSupDao(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate=jdbcTemplate;
    }





    public List<MenuSup> visualizzaMenu()
    {
        List<MenuSup> menus=new ArrayList<>();
        Streamable.of(menuSupRepository.findAll())
                .forEach(menuSup -> {
                    menus.add(menuSup);
                });
        return menus;
    }

    public String eliminaMenu(@PathVariable int idMenu) {
        MenuSup find= menuSupRepository.findByIdMenu(idMenu);
        find.setIdMenu(idMenu);
        menuSupRepository.delete(find);

        return "deleted " + idMenu;
    }

    public List<String> getMapping()
    {
        String query="SELECT nome_menu FROM MenuSup";
        List<String> resultList=jdbcTemplate.queryForList(query,String.class);
        return resultList;
    }



    public MenuSup aggiungiMenu(@RequestBody MenuSup menuSup)
    {
        return menuSupRepository.save(menuSup);
    }




}
