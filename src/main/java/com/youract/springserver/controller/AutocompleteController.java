package com.youract.springserver.controller;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.youract.springserver.model.autocomplete.AutocompleteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class AutocompleteController {

    private final AutocompleteService autocompleteService;

    @Autowired
    public AutocompleteController(AutocompleteService autocompleteService) {
        this.autocompleteService = autocompleteService;
    }


    @GetMapping("/autocomplete")
    public List<String> autocomplete() {
        int pageSize = 1; // Imposta il numero di risultati per pagina
        List<String> allKeywords = autocompleteService.getAllProducts(pageSize);

        return allKeywords;

    }





}
