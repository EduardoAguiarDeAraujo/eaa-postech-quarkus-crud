package br.eng.eaa.service;

import br.eng.eaa.model.Noticia;
import br.eng.eaa.repository.NoticiaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class NoticiaService {

    @Inject
    NoticiaRepository noticiaRepository;

    @Transactional
    public List<Noticia> listarTodas() {
        return noticiaRepository.listAll();
    }

    @Transactional
    public Optional<Noticia> buscarPorId(Long id) {
        return noticiaRepository.findByIdOptional(id);
    }

    @Transactional
    public Noticia salvar(Noticia noticia) {
        noticiaRepository.persist(noticia);
        return noticia;
    }

    @Transactional
    public Noticia atualizar(Long id, Noticia noticia) {
        return noticiaRepository.findByIdOptional(id).map(existente -> {
            existente.setTitulo(noticia.getTitulo());
            existente.setConteudo(noticia.getConteudo());
            return existente;
        }).orElseThrow(() -> new RuntimeException("Noticia não encontrada"));
    }

    @Transactional
    public boolean deletar(Long id) {
        return noticiaRepository.deleteById(id);
    }

}
