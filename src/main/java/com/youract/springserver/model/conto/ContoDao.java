package com.youract.springserver.model.conto;


import ch.qos.logback.core.joran.sanity.Pair;
import com.youract.springserver.controller.ElementoDetailsController;
import com.youract.springserver.model.elementodetails.ElementoDetails;
import com.youract.springserver.model.elementodetails.ElementoRepositoryDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ContoDao {

    @Autowired
    private ContoRepository contoRepository;

    Conto conto=new Conto();

    @Autowired
    private ElementoRepositoryDetails repositoryDetails;



    public List<Conto> visualizzaConto()
    {
        List<Conto> contoList=new ArrayList<>();
        Streamable.of(contoRepository.findAll())
                .forEach(conto->
                {
                    contoList.add(conto);
                });
        return contoList;
    }



    public Conto returnconfermaconto(@PathVariable String tavolo,@PathVariable String dataconto)
    {
        List<ElementoDetails> elementiFiltrati = repositoryDetails.findByTavoloEquals(tavolo);

        float sommaPrezzi = 0.0f;

        for (ElementoDetails elemento : elementiFiltrati) {
            sommaPrezzi += elemento.getElem().getPrezzo();
            conto.setContototale(sommaPrezzi);
            conto.setDataconto(dataconto);
        }



        return contoRepository.save(conto);

    }

    public Float returnincassocomplessivo(@PathVariable String dataconto)
    {
        List<Conto> contoFiltrati = contoRepository.findByDataconto(dataconto);

        float sommaIncassoComplessivo=0.0f;

        for(Conto conti: contoFiltrati)
        {
            sommaIncassoComplessivo+=conti.getContototale();
        }
        return sommaIncassoComplessivo;

    }

    public Float returnincassomedio(@PathVariable String dataconto)
    {
        List<Conto> contoFiltrati = contoRepository.findByDataconto(dataconto);

        float sommaIncassoComplessivo=0.0f;

        for(Conto conti: contoFiltrati)
        {
            sommaIncassoComplessivo+=conti.getContototale();
        }

        if(contoFiltrati.isEmpty())
        {
            return 0.0f;
        }

        float mediaIncassi=sommaIncassoComplessivo/contoFiltrati.size();
        return mediaIncassi;

    }


    public List<Float> listamediaconto() {

        List<String> tavoli = repositoryDetails.findDistinctTavolo();
        List<Float> mediaPerConto = new ArrayList<>();

        for (String tavolo : tavoli) {
            List<ElementoDetails> elementiFiltrati = repositoryDetails.findByTavoloEquals(tavolo);

            float sommaPrezzi = 0.0f;

            for (ElementoDetails elemento : elementiFiltrati) {
                sommaPrezzi += elemento.getElem().getPrezzo();
            }

            if (!elementiFiltrati.isEmpty()) {
                float mediaElementi = sommaPrezzi / elementiFiltrati.size();
                mediaPerConto.add(mediaElementi);
            }
        }

        return mediaPerConto;
    }











}
