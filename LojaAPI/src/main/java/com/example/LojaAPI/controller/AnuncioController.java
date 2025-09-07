package com.example.LojaAPI.controller;

import com.example.LojaAPI.model.Anuncio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.LojaAPI.repository.AnuncioRepository;
import com.example.LojaAPI.repository.UsuarioRepository;

import java.util.List;

@RestController
@RequestMapping("/anuncios")
public class AnuncioController {
    @Autowired
    private AnuncioRepository anuncioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/{usuarioId}")
    public ResponseEntity<Anuncio> criarAnuncio(@PathVariable String usuarioId, @RequestBody Anuncio anuncio) {
        return usuarioRepository.findById(usuarioId).map(usuario -> {
            anuncio.setVendedor(usuario);
            return ResponseEntity.ok(anuncioRepository.save(anuncio));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public List<Anuncio> buscar(@RequestParam String nomeItem) {
        return anuncioRepository.findByNomeItemContainingIgnoreCase(nomeItem);
    }
}
