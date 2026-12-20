package br.com.academiadosdevs.streamverse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.repository.ConteudoRepository;

@Service
public class ConteudoService {
    final ConteudoRepository conteudoRepository;

    public ConteudoService(ConteudoRepository conteudoRepository) {
        this.conteudoRepository = conteudoRepository;
    }

    public List<Conteudo> listar(String genero) {
        // sem gênero: todos os conteúdos; com gênero: só os daquele gênero
        if (genero == null || genero.isBlank()) {
            return conteudoRepository.findAll();
        }
        return conteudoRepository.findByGeneroIgnoreCase(genero);
    }
    public Conteudo BuscarId(Long id){
        return conteudoRepository.findById(id).orElse(null);
    }

    public Conteudo cadastrar(Conteudo conteudo) {
        // cadastra um novo conteudo
        return conteudoRepository.save(conteudo);
    }

    public boolean excluir(Long id) {
        if (!conteudoRepository.existsById(id)) {
            return false;
        } else {
            conteudoRepository.deleteById(id);
            return true;

        }
    }

    public Conteudo atualizar(long id, Conteudo dados) {
        Conteudo conteudo = conteudoRepository.findById(id).orElse(null);
        if (conteudo == null) {
            return null;
        } else {

            conteudo.setTitulo(dados.getTitulo());
            conteudo.setDescricao(dados.getDescricao());
            conteudo.setTipo(dados.getTipo());
            conteudo.setUrlCapa(dados.getUrlCapa());
            conteudo.setUrlBanner(dados.getUrlBanner());
            conteudo.setGenero(dados.getGenero());

            return conteudoRepository.save(conteudo);
        }
    }

}
