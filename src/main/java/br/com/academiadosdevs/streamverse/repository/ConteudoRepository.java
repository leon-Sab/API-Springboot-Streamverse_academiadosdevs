package br.com.academiadosdevs.streamverse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.academiadosdevs.streamverse.model.Conteudo;

public interface ConteudoRepository extends JpaRepository<Conteudo, Long> {
    List<Conteudo> findByGeneroIgnoreCase(String genero);

}