package com.youract.springserver.model.avvisi;


import com.youract.springserver.model.attivita.Attivita;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Service
public class AvvisiDao {

    @Autowired
    private AvvisiRepository avvisiRepository;


    public Map aggiungiAvviso(@RequestBody Avvisi avvisi)throws Exception
    {
        if(avvisi.getTitoloAvvisi()!=null)
        {
            Optional<Avvisi> loginO= avvisiRepository.findByTitoloAvvisi(avvisi.getTitoloAvvisi());
            if(loginO.isPresent()) {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Avviso già presente nel database.");
                return response;
            }else {
                avvisiRepository.save(avvisi);
                Map<String,String> response=new HashMap<>();
                response.put("message","Inserimento avvenuto con successo!");
                return response;

            }
        }
        else {
            throw  new Exception("Inserisci titolo!");

        }

    }

    public List<Avvisi> visualizzaAvvisi()
    {
        List<Avvisi> avvisis=new ArrayList<>();
        Streamable.of(avvisiRepository.findAll())
                .forEach(avvisi -> {
                    avvisis.add(avvisi);
                });
        return avvisis;

    }

    public String eliminaAvviso(@PathVariable String titoloAvvisi) {
        Avvisi find = avvisiRepository.findByTitoloAvvisiEquals(titoloAvvisi);
        find.setTitoloAvvisi(titoloAvvisi);
        avvisiRepository.delete(find);

        return "deleted " + titoloAvvisi;
    }



    public String deleteAvv(int idAvvisi)
    {
        if(avvisiRepository.existsById(idAvvisi))
        {
            avvisiRepository.deleteById(idAvvisi);
            return "deleted "+idAvvisi;
        }
        else {
            return "non esiste un'avviso con questo id";
        }
    }






}
