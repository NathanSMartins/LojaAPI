package com.example.LojaAPI.controller;

import com.example.LojaAPI.model.Mensagem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.LojaAPI.repository.MensagemRepository;
import com.example.LojaAPI.repository.UsuarioRepository;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {
    @Autowired
    private MensagemRepository mensagemRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<Mensagem> enviarMensagem(@RequestParam String remetenteId,
                                                   @RequestParam String destinatarioId,
                                                   @RequestBody String conteudo) {
        var remetente = usuarioRepository.findById(remetenteId);
        var destinatario = usuarioRepository.findById(destinatarioId);

        if(remetente.isPresent() && destinatario.isPresent()) {
            Mensagem msg = new Mensagem();
            msg.setRemetente(remetente.get());
            msg.setDestinatario(destinatario.get());
            msg.setConteudo(conteudo);
            return ResponseEntity.ok(mensagemRepository.save(msg));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{usuarioId}")
    public List<Mensagem> inbox(@PathVariable String usuarioId) {
        return mensagemRepository.findByDestinatarioId(usuarioId);
    }
}
