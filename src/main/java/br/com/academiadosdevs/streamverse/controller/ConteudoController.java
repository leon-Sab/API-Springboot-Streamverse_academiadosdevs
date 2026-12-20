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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.service.ConteudoService;
import br.com.academiadosdevs.streamverse.service.VideoService;
@CrossOrigin
@RequestMapping("/conteudos")
@RestController
public class ConteudoController {

    private final ConteudoService conteudoService;
    private final VideoService videoService;

    public ConteudoController(ConteudoService conteudoService, VideoService videoService) {
        this.conteudoService = conteudoService;
        this.videoService = videoService;
    }

    // GET /conteudos ou GET /conteudos?genero=Ação
    @GetMapping
    public ResponseEntity<List<Conteudo>> listarfilme(@RequestParam(required = false) String genero) {
        return ResponseEntity.ok(conteudoService.listar(genero));
    }

    // GET /conteudos/{id}/videos: o front usa para as miniaturas e o player
    @GetMapping("/{id}/videos")
    public ResponseEntity<List<Video>> listarVideos(@PathVariable Long id) {
        if (conteudoService.BuscarId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(videoService.listarDoConteudo(id));
    }

    // POST /conteudos/{id}/videos: o Painel cadastra o vídeo já ligado ao conteúdo
    @PostMapping("/{id}/videos")
    public ResponseEntity<Video> cadastrarVideo(@PathVariable Long id, @RequestBody Video video) {
        Video salvo = videoService.cadastrarNoConteudo(id, video);
        if (salvo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Conteudo> listarFilmesPorId(@PathVariable long id) {
        Conteudo conteudo = conteudoService.BuscarId(id);
        if (conteudo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(conteudo);
    }

    @PostMapping
    public ResponseEntity<Conteudo> cadastrarFilme(@RequestBody Conteudo conteudo) {
        Conteudo conteudoCadastrado = conteudoService.cadastrar(conteudo);
        return ResponseEntity.status(HttpStatus.CREATED).body(conteudoCadastrado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Conteudo> atualizarFilme(@PathVariable long id, @RequestBody Conteudo conteudo) {
        Conteudo conteudoAtualizado = conteudoService.atualizar(id, conteudo);
        if (conteudoAtualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(conteudoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!conteudoService.excluir(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
