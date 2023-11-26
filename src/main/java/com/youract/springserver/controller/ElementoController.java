package com.youract.springserver.controller;

import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.elemento.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@RestController
public class ElementoController {

    @Autowired
    private ElementoDao elementoDao;



    @GetMapping("/elemento/get-all")
    public List<Elemento> visualizzaElemento()
    {

        return elementoDao.visualizzaElemento();
    }



 @GetMapping("/elemento/tradotto/{categoriaPiatto}")
  public List<ElementoTradotto> visualizzaElementoByLingua(@PathVariable CategoriaPiatto categoriaPiatto) {

    return elementoDao.visualizzaelementobylingua(categoriaPiatto);

  }




    @PostMapping("/elemento/save/{nomeMenu}")
    public Elemento aggiungiElemento(@RequestBody Elemento elemento,@PathVariable String nomeMenu)
    {
        return elementoDao.aggiungiElemento(elemento,nomeMenu);
    }

    @GetMapping("/elemento/{categoria}")
    public List<Elemento> visualizzaElementoByCategoria(@PathVariable CategoriaPiatto categoria)
    {
        return elementoDao.visualizzaElementoByCategoria(categoria);

    }

    @PatchMapping("/elemento/delete/{nome}")
    public String eliminaElemento(@RequestBody Elemento elemento)
    {
        return elementoDao.eliminaElemento(elemento);
    }



    @PutMapping("/updateElemento")
    public Elemento updateElemento(@RequestBody Elemento elemento)
    {
        return elementoDao.updateElemento(elemento);
    }



}
