package com.youract.springserver.controller;

import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.admin.AmministratoreDao;
import com.youract.springserver.model.admin.AmministratoreRepository;
import com.youract.springserver.model.attivita.AttivitaRepository;
import com.youract.springserver.model.dipendente.Dipendente;
import org.hibernate.annotations.Check;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;


import java.util.*;


@RestController
public class AmministratoreController {

    @Autowired
    private AmministratoreDao amministratoreDao;
    @Autowired
    private AmministratoreRepository amministratoreRepository;
    @Autowired
    private AttivitaRepository attivitaRepository;


    @GetMapping("/amministratore/get-all")
    public List<Amministratore> visualizzaAmministratori()
    {
        return amministratoreDao.visualizzaAmministratori();
    }


    @PostMapping("/amministratore/check")
    public Map checkUsernameAndPassword(@RequestBody Amministratore amministratore) throws Exception {

        return amministratoreDao.checkUsernameAndPassword(amministratore);
    }



    @PutMapping("/amministratore/add")
    public Map aggiungiAmministratore(@RequestBody Amministratore amministratore)throws Exception
    {
        return amministratoreDao.aggiungiAmministratore(amministratore);

    }



    @PutMapping("/updateAdmin")
    public Amministratore modificaAmministratore(@RequestBody Amministratore amministratore)
    {
         return amministratoreDao.modificaAmministratore(amministratore);
    }







}
