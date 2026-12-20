package br.com.academiadosdevs.streamverse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.repository.ConteudoRepository;
import br.com.academiadosdevs.streamverse.repository.VideoRepository;

@Service
public class VideoService {
    private final VideoRepository videoRepository;
    private final ConteudoRepository conteudoRepository;

    public VideoService(VideoRepository videoRepository, ConteudoRepository conteudoRepository) {
        this.videoRepository = videoRepository;
        this.conteudoRepository = conteudoRepository;
    }

    // Vídeos de um conteúdo, em ordem de temporada e episódio.
    public List<Video> listarDoConteudo(Long conteudoId) {
        return videoRepository.findByConteudoIdOrderByTemporadaAscNumeroAscIdAsc(conteudoId);
    }

    // Cadastra um vídeo já ligado ao conteúdo. Devolve null se o conteúdo não existir.
    public Video cadastrarNoConteudo(Long conteudoId, Video video) {
        Conteudo conteudo = conteudoRepository.findById(conteudoId).orElse(null);
        if (conteudo == null) {
            return null;
        }
        video.setConteudo(conteudo);
        return cadastrar(video);
    }

    public List<Video> listar() {
        return videoRepository.findAll();
    }

    public Video cadastrar(Video video) {
        video.setSegundosAssistidos(0);
        return videoRepository.save(video);
    }

    public Video atualizar(Long id, Video dados) {
        Video video = videoRepository.findById(id).orElse(null);
        if (video == null) {
            return null;
        }

        video.setTitulo(dados.getTitulo());
        video.setTemporada(dados.getTemporada());
        video.setNumero(dados.getNumero());
        video.setUrlYoutube(dados.getUrlYoutube());
        video.setFimAberturaSegundos(dados.getFimAberturaSegundos());

        return videoRepository.save(video);
    }

    public Video atualizarProgresso(Long id, Integer segundosAssistidos) {
        Video video = videoRepository.findById(id).orElse(null);
        if (video == null) {
            return null;
        }

        video.setSegundosAssistidos(segundosAssistidos);
        return videoRepository.save(video);
    }

    public boolean excluir(Long id) {
        if (!videoRepository.existsById(id)) {
            return false;
        }

        videoRepository.deleteById(id);
        return true;
    }
}
