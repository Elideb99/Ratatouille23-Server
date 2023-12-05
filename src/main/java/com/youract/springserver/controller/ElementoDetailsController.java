package com.youract.springserver.controller;

import com.youract.springserver.model.conto.Conto;
import com.youract.springserver.model.conto.ContoRepository;
import com.youract.springserver.model.elemento.CategoriaPiatto;
import com.youract.springserver.model.elemento.Elemento;
import com.youract.springserver.model.elemento.ElementoRepository;
import com.youract.springserver.model.elementodetails.ElementoDaoDetails;
import com.youract.springserver.model.elementodetails.ElementoDetails;
import com.youract.springserver.model.elementodetails.ElementoDetailsDTO;
import com.youract.springserver.model.elementodetails.ElementoRepositoryDetails;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.HttpSessionMutexListener;

import javax.sql.DataSource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
public class ElementoDetailsController {

    @Autowired
    private ElementoDaoDetails elementoDaoDetails;

    private final JdbcTemplate jdbcTemplate;



    @Autowired
    private ElementoRepositoryDetails repositoryDetails;
    @Autowired
    private ElementoRepository elementoRepository;
    @Autowired
    private ContoRepository contoRepository;


    @Autowired
    public ElementoDetailsController(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate=jdbcTemplate;

    }


    @GetMapping("/elementod/get-all")
    public List<ElementoDetails> visualizzaElementod()
    {
        return elementoDaoDetails.visualizzaElDetails();
    }

   /* @DeleteMapping("/elementod/delete/{idElementod}")
    public String deleteelementod(@PathVariable int idElementod)
    {
        return elementoDaoDetails.deleteelementod(idElementod);
    }*/


    @PostMapping("/elementod/save/{nome}")
    public ElementoDetails aggiungiElementoDetails(@RequestBody ElementoDetails elementoDetails,@PathVariable String nome) throws Exception
    {
        return elementoDaoDetails.inserisciElementoD(elementoDetails,nome);
    }


    @GetMapping("/fk/{tavolo}")
    public List<ElementoDetailsDTO> getElementoByfk(@PathVariable String tavolo) {

        return elementoDaoDetails.getElementoByfk(tavolo);
    }

    @PatchMapping("/update/{idElementod}")
    public ResponseEntity<String> modificaElementoDetails(@PathVariable int idElementod, @RequestBody ElementoDetailsDTO patchData) {
        return elementoDaoDetails.modificaElementoDetails(idElementod,patchData);
    }


    @PatchMapping("/delete/{idElementod}")
    public ResponseEntity<String> deleteElementoDetails(@PathVariable int idElementod,@RequestBody ElementoDetailsDTO patchData) {
        return elementoDaoDetails.deleteElementoDetails(idElementod, patchData);
    }




    @GetMapping("/filtraTavoloCategoria/{tavolo}/{categoriaPiatto}")
    public List<String> filtraPerTavoloAndCategoria(@PathVariable String tavolo,@PathVariable CategoriaPiatto categoriaPiatto)
    {
        return elementoDaoDetails.getByTavoloAndCategoria(tavolo,categoriaPiatto);
    }



    @PostMapping("/sommaconto/{tavolo}")
    public Float sommaPrezziPerTavolo(@PathVariable String tavolo) {
        return elementoDaoDetails.sommaPrezziPerTavolo(tavolo);
    }

    @PostMapping("/somma/{tavolo}")
    public List<String> returnPrezziPerTavolo(@PathVariable String tavolo) {
        return elementoDaoDetails.returnPrezziPerTavolo(tavolo);
    }



















}
