package com.youract.springserver.model.dipendente;

import com.youract.springserver.controller.DipendenteController;
import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.admin.AmministratoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.beans.BeanProperty;
import java.util.*;

@Service
public class DipendenteDao {

    @Autowired
    public DipendenteRepository repository;
    @Autowired
    public AmministratoreRepository amministratoreRepository;


    public Amministratore amministratore=new Amministratore();


    public Map checkUsernameAndPasswordDip(@RequestBody Dipendente dipendente,@PathVariable String incarico)throws Exception
    {
        if(dipendente.getEmailDipendente()!=null && dipendente.getPasswordDipendente()!=null)
        {
            Optional<Dipendente> loginO= repository.findByEmailDipendenteAndPasswordDipendenteAndIncaricoDipendente(dipendente.getEmailDipendente(),dipendente.getPasswordDipendente(),incarico);
            if(loginO.isPresent()) {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Login effettuato con successo!");
                return response;
            }
            else {
                throw new Exception("Email o Password incorretti.");
            }
        }
        else {
            throw  new Exception("Inserisci Email o Password!");
        }

    }



    public List<Dipendente> visualizzaDipendenti()
    {
        List<Dipendente> dipendentes=new ArrayList<>();
        Streamable.of(repository.findAll())
                .forEach(dipendente -> {
                    dipendentes.add(dipendente);
                });
        return dipendentes;

    }



    public String deletedEmployee(int idDipendente)
    {
        if(repository.existsById(idDipendente)) {
            repository.deleteById(idDipendente);
            return "deleted " + idDipendente;
        }
        else {
            return "non esiste un dipendente con questo id";
        }

    }


    public String eliminaDipendente(@PathVariable String emailDipendente)
    {
        Dipendente find=repository.findByEmailDipendenteEquals(emailDipendente);
        find.setEmailDipendente(emailDipendente);
        repository.delete(find);

        return "deleted "+emailDipendente;
    }



    public Dipendente updateDipendente(Dipendente dipendente)
    {
        String emailDipendente= dipendente.getEmailDipendente();
        Dipendente find=repository.findByEmailDipendenteEquals(emailDipendente);
        find.setEmailDipendente(dipendente.getEmailDipendente());
        find.setPasswordDipendente(dipendente.getPasswordDipendente());

        return repository.save(find);

    }

    public Map inserisciDip(@RequestBody Dipendente dipendente) throws Exception
    {
        if(dipendente.getEmailDipendente()!=null)
        {
            Optional<Dipendente> find=repository.findByEmailDipendente(dipendente.getEmailDipendente());

            if(find.isPresent())
            {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Il dipendente è già presente nel database.");

                return response;
            }
            else
            {
                Integer id=amministratore.getIdAdmin();
                dipendente.setAmministratore(amministratoreRepository.findByIdAdmin(id));
                repository.save(dipendente);
                Map<String,String> response=new HashMap<>();
                response.put("message","Inserimento avvenuto con successo!");
                return response;

            }


        }
        else {
            throw  new Exception("Inserisci L'email corretta!");
        }

    }


    }










