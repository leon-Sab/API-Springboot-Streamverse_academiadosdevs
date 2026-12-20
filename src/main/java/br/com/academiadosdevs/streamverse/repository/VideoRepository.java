package br.com.academiadosdevs.streamverse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.academiadosdevs.streamverse.model.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByConteudoIdOrderByTemporadaAscNumeroAscIdAsc(Long conteudoId);
}
