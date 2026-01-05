package br.eng.eaa.repository;

import br.eng.eaa.model.Noticia;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NoticiaRepository implements PanacheRepository<Noticia> {

}
