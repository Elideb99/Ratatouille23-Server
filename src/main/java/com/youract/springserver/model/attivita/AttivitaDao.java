package com.youract.springserver.model.attivita;


import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.admin.AmministratoreRepository;
import com.youract.springserver.model.dipendente.Dipendente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Service
public class AttivitaDao {

    @Autowired
    private AttivitaRepository attivitaRepository;

    public Amministratore amministratore=new Amministratore();
    @Autowired
    private AmministratoreRepository amministratoreRepository;


    public List<Attivita> visualizzaAttivita()
    {
        List<Attivita> attivitas=new ArrayList<>();
        Streamable.of(attivitaRepository.findAll())
                .forEach(attivita -> {
                    attivitas.add(attivita);
                });
        return attivitas;

    }

    public Map aggiungiAttività(@RequestBody Attivita attivita)throws Exception
    {
        if(attivita.getNomeAttivita()!=null)
        {
            Optional<Attivita> loginO= attivitaRepository.findByNomeAttivita(attivita.getNomeAttivita());
            if(loginO.isPresent()) {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Attività già presente nel database.");
                return response;
            }else {
                inserisciAttivita(attivita);
                Map<String,String> response=new HashMap<>();
                response.put("message","Inserimento avvenuto con successo!");
                return response;

            }
        }
        else {
            throw  new Exception("Inserisci id attivita!");

        }

    }

    public String deleteAct(int idAttivita)
    {
        if(attivitaRepository.existsById(idAttivita)) {
            attivitaRepository.deleteById(idAttivita);
            return "deleted " + idAttivita;
        }
        else {
            return "non esiste un'attività con questo id";
        }

    }

    public Attivita inserisciAttivita(@RequestBody Attivita attivita)
    {
        Integer id=amministratore.getIdAdmin();
        attivita.setAmministratore(amministratoreRepository.findByIdAdmin(id));
        return attivitaRepository.save(attivita);
    }

    public String eliminaAttivita(@PathVariable String nomeAttivita)
    {
        Attivita find= attivitaRepository.findByNomeAttivitaEquals(nomeAttivita);
        find.setNomeAttivita(nomeAttivita);
        attivitaRepository.delete(find);

        return "deleted "+ nomeAttivita;
    }


    public Attivita modificaAttivita(Attivita attivita)
    {
        String nomeAttivita=attivita.getNomeAttivita();
        Attivita find=attivitaRepository.findByNomeAttivitaEquals(nomeAttivita);
        find.setNomeAttivita(attivita.getNomeAttivita());
        find.setIndirizzoAttivita(attivita.getIndirizzoAttivita());
        find.setCittaAttivita(attivita.getCittaAttivita());
        find.setTelefonoAttivita(attivita.getTelefonoAttivita());
        find.setTipoAttivita(attivita.getTipoAttivita());

        return attivitaRepository.save(find);
    }


}
