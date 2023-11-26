package com.youract.springserver.controller;


import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.attivita.Attivita;
import com.youract.springserver.model.attivita.AttivitaDao;
import com.youract.springserver.model.attivita.AttivitaRepository;
import com.youract.springserver.model.avvisi.AvvisiRepository;
import com.youract.springserver.model.dipendente.Dipendente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class AttivitaController {

    @Autowired
    private AttivitaDao attivitaDao;
    @Autowired
    private AttivitaRepository attivitaRepository;
    @Autowired
    private AvvisiRepository avvisiRepository;


    @PutMapping("/attivita/add")
    public Map aggiungiAttivita(@RequestBody Attivita attivita) throws Exception {
        return attivitaDao.aggiungiAttività(attivita);

    }

    @GetMapping("/attivita/get-all")
    public List<Attivita> visualizzaAttivita()
    {
        return attivitaDao.visualizzaAttivita();
    }

    @DeleteMapping("/attivita/delete/{idAttivita}")
    public String deleteAct(@PathVariable int idAttivita)
    {
        return attivitaDao.deleteAct(idAttivita);
    }

    @PatchMapping("/elimina/{nomeAttivita}")
    public String eliminaAttivita(@PathVariable String nomeAttivita)
    {
        return attivitaDao.eliminaAttivita(nomeAttivita);
    }


    @PutMapping("/updateAct")
    public Attivita modificaAttivita(@RequestBody Attivita attivita)
    {
        return attivitaDao.modificaAttivita(attivita);
    }



}
