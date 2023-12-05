package com.youract.springserver.model.elementodetails;


import com.youract.springserver.model.elemento.CategoriaPiatto;
import com.youract.springserver.model.elemento.Elemento;
import com.youract.springserver.model.elemento.ElementoDao;
import com.youract.springserver.model.elemento.ElementoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ElementoDaoDetails {

    @Autowired
    private ElementoRepositoryDetails elementoRepositoryDetails;

    public Elemento elemento=new Elemento();
    @Autowired
    private ElementoRepository elementoRepository;


    public List<ElementoDetails> visualizzaElDetails()
    {
        List<ElementoDetails> elementoDetailsList=new ArrayList<>();
        Streamable.of(elementoRepositoryDetails.findAll())
                .forEach(elementoDetails -> {
                    elementoDetailsList.add(elementoDetails);
                });
        return elementoDetailsList;
    }


    public List<ElementoDetailsDTO> getElementoByfk(@PathVariable String tavolo) {
        List<ElementoDetails> elementoDetailsList = elementoRepositoryDetails.findByTavoloEquals(tavolo);

        List<ElementoDetailsDTO> dtoList = elementoDetailsList.stream()
                .map(elementoDetails -> {
                    ElementoDetailsDTO dto = new ElementoDetailsDTO();
                    dto.setId(elementoDetails.getIdElementod());
                    dto.setNote(elementoDetails.getNote());
                    dto.setTavolo(elementoDetails.getTavolo());
                    dto.setQuantita(elementoDetails.getQuantita());
                    dto.setFk_elemento(elementoDetails.getElem().getNome());

                    return dto;
                })
                .collect(Collectors.toList());

        return dtoList;
    }

    public ResponseEntity<String> modificaElementoDetails(@PathVariable int idElementod, @RequestBody ElementoDetailsDTO patchData) {
        try {

            List<ElementoDetails> elementoDetailsList = elementoRepositoryDetails.findByIdElementod(idElementod);

            for (ElementoDetails elementoDetails : elementoDetailsList) {
                if (patchData.getQuantita() > 0) {
                    elementoDetails.setQuantita(patchData.getQuantita());
                }
                if (patchData.getNote() != null) {
                    elementoDetails.setNote(patchData.getNote());
                }

                elementoRepositoryDetails.save(elementoDetails);
            }

            return ResponseEntity.ok("Patch applicate con successo con l'id: " + idElementod);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore durante l'applicazione delle patch: " + e.getMessage());
        }
    }

    public ResponseEntity<String> deleteElementoDetails(@PathVariable int idElementod,@RequestBody ElementoDetailsDTO patchData) {
        try {

            List<ElementoDetails> elementoDetailsList = elementoRepositoryDetails.findByIdElementod(idElementod);

            for (ElementoDetails elementoDetails : elementoDetailsList) {
                if (patchData.getQuantita() > 0) {
                    elementoDetails.setQuantita(patchData.getQuantita());
                }
                if (patchData.getNote() != null) {
                    elementoDetails.setNote(patchData.getNote());
                }
                elementoRepositoryDetails.delete(elementoDetails);
            }

            return ResponseEntity.ok("Patch applicate con successo!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore durante l'applicazione delle patch: " + e.getMessage());
        }
    }


    public String deleteelementod(int idElementod)
    {
        if(elementoRepositoryDetails.existsById(idElementod))
        {
            elementoRepositoryDetails.deleteById(idElementod);
            return "deleted "+idElementod;
        }
        else {
            return "non esiste un elemento con questo id";
        }
    }


    public Float sommaPrezziPerTavolo(@PathVariable String tavolo) {
        List<ElementoDetails> elementiFiltrati = elementoRepositoryDetails.findByTavoloEquals(tavolo);

        float sommaPrezzi = 0.0f;

        for (ElementoDetails elemento : elementiFiltrati) {
            float prezzoElemento= elemento.getElem().getPrezzo();
            int quantitaElemento=elemento.getQuantita();
            sommaPrezzi+=prezzoElemento*quantitaElemento;
        }

        return sommaPrezzi;
    }


    public ElementoDetails inserisciElementoD(@RequestBody ElementoDetails elementoDetails, @PathVariable String nomeElemento)
    {
        elementoDetails.setElem(elementoRepository.findByNome(nomeElemento));
        return elementoRepositoryDetails.save(elementoDetails);
    }


    public List<String> returnPrezziPerTavolo(@PathVariable String tavolo) {
        List<ElementoDetails> elementiFiltrati = elementoRepositoryDetails.findByTavoloEquals(tavolo);

        List<String> prezzi = new ArrayList<>();

        for (ElementoDetails elemento : elementiFiltrati) {
            prezzi.add(String.valueOf(elemento.getElem().getPrezzo()));
        }

        return prezzi;
    }

    public List<String> getByTavoloAndCategoria(@PathVariable String tavolo,@PathVariable CategoriaPiatto categoriaPiatto)
    {
        List<ElementoDetails> elementiFiltratiTavolo=elementoRepositoryDetails.findByTavoloEquals(tavolo);

        List<String> elementiFiltratiTavoloECategorie= new ArrayList<>();

        for(ElementoDetails elementoDetails:elementiFiltratiTavolo)
        {
            Elemento elemento=elementoDetails.getElem();
            if(elemento.getCategoria() == categoriaPiatto)
            {
                elementiFiltratiTavoloECategorie.add(String.valueOf(elemento.getNome()));

            }
        }

        return elementiFiltratiTavoloECategorie;
    }







}
