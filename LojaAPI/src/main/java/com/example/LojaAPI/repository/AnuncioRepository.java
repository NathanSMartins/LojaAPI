package com.example.LojaAPI.repository;

import com.example.LojaAPI.model.Anuncio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnuncioRepository extends JpaRepository<Anuncio, String> {
    List<Anuncio> findByNomeItemContainingIgnoreCase(String nomeItem);
}
