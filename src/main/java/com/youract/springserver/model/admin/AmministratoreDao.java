package com.youract.springserver.model.admin;

import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.dipendente.DipendenteDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Service
public class AmministratoreDao {
    @Autowired
    private AmministratoreRepository amministratoreRepository;


    public Map aggiungiAmministratore(@RequestBody Amministratore amministratore) throws Exception
    {

        if(amministratore.getUsernameAdmin()!=null)
        {
            Optional<Amministratore> login=amministratoreRepository.findByUsernameAdmin(amministratore.getUsernameAdmin());

            if(login.isPresent())
            {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Admin già presente nel database.");

                return response;
            }
            else {
                amministratoreRepository.save(amministratore);
                Map<String,String> response=new HashMap<>();
                response.put("message","Inserimento avvenuto con successo!");
                return response;
            }



        }
        else {
            throw  new Exception("Inserisci Username o Password!");
        }

    }


    public List<Amministratore> visualizzaAmministratori()
    {
        List<Amministratore> amministratores=new ArrayList<>();
        Streamable.of(amministratoreRepository.findAll())
                .forEach(amministratore -> {
                    amministratores.add(amministratore);
                });
        return amministratores;
    }

    public void delete(int idAmministratore)
    {
        amministratoreRepository.deleteById(idAmministratore);

    }



    public Map checkUsernameAndPassword(@RequestBody Amministratore amministratore)throws Exception
    {

        if(amministratore.getUsernameAdmin()!=null && amministratore.getPasswordAdmin()!=null )
        {

            Optional<Amministratore> loginO= amministratoreRepository.findByUsernameAdminAndPasswordAdmin(amministratore.getUsernameAdmin(), amministratore.getPasswordAdmin());
            if(loginO.isPresent()) {

                Map<String, String> response = new HashMap<>();
                response.put("message", "Login effettuato con successo!");
                return response;
            }
            else {

                throw new Exception("Username o Password incorretti.");

            }
        }
        else {

            throw  new Exception("Inserisci Username o Password!");
        }


    }

    public Amministratore modificaAmministratore(Amministratore amministratore)
    {
        String emailAdmin= amministratore.getEmailAdmin();
        Amministratore find=amministratoreRepository.findByEmailAdmin(emailAdmin);
        find.setEmailAdmin(amministratore.getEmailAdmin());
        find.setPasswordAdmin(amministratore.getPasswordAdmin());
        find.setConfermapasswordAdmin(amministratore.getConfermapasswordAdmin());

        return amministratoreRepository.save(find);

    }



}
