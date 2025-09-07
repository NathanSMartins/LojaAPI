package com.example.LojaAPI.repository;

import com.example.LojaAPI.model.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem, String> {
    List<Mensagem> findByDestinatarioId(String destinatarioId);
}
