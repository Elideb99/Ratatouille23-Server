package com.youract.springserver.controller;


import com.youract.springserver.model.avvisi.Avvisi;
import com.youract.springserver.model.avvisi.AvvisiRepository;
import com.youract.springserver.model.avvisi.AvvisiDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class AvvisiController {

    @Autowired
    private AvvisiDao avvisiDao;

    @Autowired
    private AvvisiRepository avvisiRepository;

    @GetMapping("/avvisi/get-all")
    public List<Avvisi> visualizzaAvvisi()
    {
        return avvisiDao.visualizzaAvvisi();
    }

    @PutMapping("/avvisi/add")
    public Map aggiungiAvviso(@RequestBody Avvisi avvisi)throws Exception
    {
        return avvisiDao.aggiungiAvviso(avvisi);
    }

    @PatchMapping("/avvisi/delete/{titoloAvvisi}")
    public String eliminaAvvisi(@PathVariable String titoloAvvisi)
    {
        return avvisiDao.eliminaAvviso(titoloAvvisi);
    }


    @DeleteMapping("/delete/{idAvvisi}")
   public String deleteAvv(@PathVariable int idAvvisi)
    {
        return avvisiDao.deleteAvv(idAvvisi);
    }




}
