package com.youract.springserver.model.elemento;


import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.menusup.MenuSup;
import com.youract.springserver.model.menusup.MenuSupDao;
import com.youract.springserver.model.menusup.MenuSupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


@Service
public class ElementoDao {

    @Autowired
    private ElementoRepository elementoRepository;

    @Autowired
    private MenuSupRepository menuSupRepository;

    @Autowired
    private MessageSource messageSource;




    public List<Elemento> visualizzaElemento()
    {
        List<Elemento> elementos=new ArrayList<>();
        Streamable.of(elementoRepository.findAll())
                .forEach(elemento -> {
                    elementos.add(elemento);
                });
        return elementos;
    }



    public List<ElementoTradotto> visualizzaelementobylingua(@PathVariable CategoriaPiatto categoriaPiatto)
    {

        Locale englishLocale = new Locale("en", "EN");
        List<ElementoTradotto> elementiTradotti = new ArrayList<>();

        elementoRepository.findAll().forEach(elemento -> {

            if(categoriaPiatto==null || categoriaPiatto.equals(elemento.getCategoria())) {
                String key = "elemento.nome." + elemento.getIdElemento();
                String ingredientiKey = "elemento.ingredienti." + elemento.getIdElemento();
                String categoriaKey = "elemento.categoria." + elemento.getIdElemento();

                String nomeTradotto = messageSource.getMessage(key, null, englishLocale);
                String ingredientiTradotti = messageSource.getMessage(ingredientiKey, null, englishLocale);
                String categoria = messageSource.getMessage(categoriaKey, null, englishLocale);

                ElementoTradotto elementoTradotto = new ElementoTradotto();
                elementoTradotto.setNome(nomeTradotto);
                elementoTradotto.setIngredienti(ingredientiTradotti);
                elementoTradotto.setCategoriaPiatto(categoria);

                elementiTradotti.add(elementoTradotto);
            }
        });

        return elementiTradotti;
    }



    public Elemento aggiungiElemento(@RequestBody Elemento elemento,@PathVariable String nomeMenu)
    {
        elemento.setMenuSup(menuSupRepository.findByNomeMenu(nomeMenu));
        return elementoRepository.save(elemento);
    }


    public List<Elemento> visualizzaElementoByCategoria(@PathVariable CategoriaPiatto categoria)
    {
        List<Elemento> elementos=new ArrayList<>();
        Streamable.of(elementoRepository.findByCategoria(categoria))
                .forEach(elemento -> {
                    elementos.add(elemento);
                });
        return elementos;
    }

    public String eliminaElemento(@RequestBody Elemento elemento)
    {
        String nomeElemento= elemento.getNome();
        Elemento find=elementoRepository.findByNome(nomeElemento);
        find.setNome(elemento.getNome());
        elementoRepository.delete(find);

        return "deleted "+nomeElemento;
    }


    public Elemento updateElemento(Elemento elemento)
    {
        String nomeElemento=elemento.getNome();
        Elemento find=elementoRepository.findByNome(nomeElemento);
        find.setIdElemento(elemento.getIdElemento());
        find.setNome(elemento.getNome());
        find.setPrezzo(elemento.getPrezzo());
        find.setIngredienti(elemento.getIngredienti());
        find.setAllergeni(elemento.getAllergeni());

        return elementoRepository.save(find);
    }



}
