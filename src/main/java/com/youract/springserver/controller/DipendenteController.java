package com.youract.springserver.controller;

import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.admin.AmministratoreDao;
import com.youract.springserver.model.admin.AmministratoreRepository;
import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.dipendente.DipendenteDao;
import com.youract.springserver.model.dipendente.DipendenteRepository;


import org.hibernate.service.spi.InjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.expression.ExpressionException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;


@RestController
public class DipendenteController {

    @Autowired
    public DipendenteDao dipendenteDao;



    @GetMapping("/dipendente/get-all")
    public List<Dipendente> visualizzaDipedenti()
    {
        return dipendenteDao.visualizzaDipendenti();
    }

    //LOGIN
    @PostMapping("/dipendente/check/{incaricoDipendente}")
    public Map checkEmailAndPassword(@RequestBody Dipendente dipendente,@PathVariable String incaricoDipendente) throws Exception {

        return dipendenteDao.checkUsernameAndPasswordDip(dipendente,incaricoDipendente);
    }

    @PutMapping("/updateDipendente")
    public Dipendente updateDipendente(@RequestBody Dipendente dipendente)
    {
        return dipendenteDao.updateDipendente(dipendente);
    }

    @PatchMapping("/eliminaby/{emailDipendente}")
    public String eliminaDipendente(@PathVariable String emailDipendente)
    {
        return dipendenteDao.eliminaDipendente(emailDipendente);
    }


    @PutMapping("/amministratore/dipendente")
    public Dipendente inserisciDipendente(@RequestBody Dipendente dipendente)throws Exception
    {
       return dipendenteDao.inserisciDip(dipendente);
    }

























}