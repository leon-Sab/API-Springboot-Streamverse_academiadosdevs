package br.com.academiadosdevs.streamverse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.service.VideoService;
@CrossOrigin
@RequestMapping("/videos")
@RestController
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public ResponseEntity<List<Video>> listar() {
        return ResponseEntity.ok(videoService.listar());
    }

    @PostMapping
    public ResponseEntity<Video> cadastrar(@RequestBody Video video) {
        Video salvo = videoService.cadastrar(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> atualizar(@PathVariable Long id, @RequestBody Video video) {
        Video atualizado = videoService.atualizar(id, video);
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!videoService.excluir(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/progresso")
    public ResponseEntity<Video> atualizarProgresso(
            @PathVariable Long id,
            @RequestBody Video dados) {
        Video atualizado = videoService.atualizarProgresso(id, dados.getSegundosAssistidos());
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizado);
    }
}
