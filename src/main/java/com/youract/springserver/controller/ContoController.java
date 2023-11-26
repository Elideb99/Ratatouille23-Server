package com.youract.springserver.controller;


import ch.qos.logback.core.joran.sanity.Pair;
import com.youract.springserver.model.conto.Conto;
import com.youract.springserver.model.conto.ContoDao;
import com.youract.springserver.model.conto.ContoRepository;
import com.youract.springserver.model.elementodetails.ElementoDetails;
import com.youract.springserver.model.elementodetails.ElementoRepositoryDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ContoController {

    @Autowired
    private ContoRepository contoRepository;

    @Autowired
    private ElementoDetailsController elementoDetailsController;

    @Autowired
    private ElementoRepositoryDetails repositoryDetails;

    @Autowired
    private ContoDao contoDao;

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ContoController(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate=jdbcTemplate;
    }



    @PostMapping("/confermaconto/{tavolo}/{dataconto}")
    public Conto returnconto(@PathVariable String tavolo,@PathVariable String dataconto)
    {
        return contoDao.returnconfermaconto(tavolo,dataconto);

    }

    @GetMapping("/conto/get-all")
    public List<Conto> visualizzaConto()
    {
        return contoDao.visualizzaConto();
    }




    @GetMapping("/incassocomplessivo/{dataconto}")
    public Float returnincassocomplessivo(@PathVariable String dataconto)
    {
         return contoDao.returnincassocomplessivo(dataconto);
    }

    @GetMapping("/incassomedio/{dataconto}")
    public Float returnincassomedio(@PathVariable String dataconto)
    {
        return contoDao.returnincassomedio(dataconto);
    }


    @GetMapping("/returnlist")
    public List<Float> returnlist()
    {
        return contoDao.listamediaconto();
    }





}
