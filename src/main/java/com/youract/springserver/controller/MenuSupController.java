package com.youract.springserver.controller;


import com.youract.springserver.model.attivita.Attivita;
import com.youract.springserver.model.menusup.MenuSup;
import com.youract.springserver.model.menusup.MenuSupDao;
import com.youract.springserver.model.menusup.MenuSupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MenuSupController {


    @Autowired
    private MenuSupDao menuSupDao;

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public MenuSupController(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate=jdbcTemplate;
    }


    @GetMapping("/menu/get-all")
    public List<MenuSup> visualizzaMenu()
    {

        return menuSupDao.visualizzaMenu();
    }


    @PostMapping("/menu/save")
    public MenuSup save(@RequestBody MenuSup menuSup)
    {
        return menuSupDao.aggiungiMenu(menuSup);
    }



    @PatchMapping("/menu/delete/{idMenu}")
    public String delete(@PathVariable int idMenu)
    {
        return menuSupDao.eliminaMenu(idMenu);
    }


    @GetMapping("/getmapping")
    public List<String> getMapping()
    {
       return menuSupDao.getMapping();
    }




}
