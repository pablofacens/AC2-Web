package com.prova.ac2.controller;

import com.prova.ac2.model.Eventos;
import com.prova.ac2.repository.EventosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/eventos")
public class EventosController {
    
    @Autowired
    private EventosRepository eventoRepository;
    
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody Eventos evento) {
        // Validações
        if (evento.getTitulo() == null || evento.getTitulo().isEmpty()) {
            return ResponseEntity.badRequest().body("Título não pode estar vazio");
        }
        if (evento.getOrganizador() == null || evento.getOrganizador().isEmpty()) {
            return ResponseEntity.badRequest().body("Organizador não pode estar vazio");
        }
        if (evento.getCategoria() == null || evento.getCategoria().isEmpty()) {
            return ResponseEntity.badRequest().body("Categoria caziaaa");
        }
        if (evento.getLocal() == null || evento.getLocal().isEmpty()) {
            return ResponseEntity.badRequest().body("Vazio local");
        }
        if (evento.getDataEvento() == null) {
            return ResponseEntity.badRequest().body("Data zero");
        }
        if (evento.getValorIngresso() < 0) {
            return ResponseEntity.badRequest().body("Não pode ser negativo");
        }
        if (evento.getVagasDisponiveis() < 0) {
            return ResponseEntity.badRequest().body("Não pode ser negativo as vagass");
        }
        evento.setStatus("ABERTO");
        Eventos novoEvento = eventoRepository.save(evento);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEvento);
    }
    
    @GetMapping("/listar")
    public ResponseEntity<?> listarTodos() {
        List<Eventos> eventos = eventoRepository.findAll();
        if (eventos.isEmpty()) {
            return ResponseEntity.ok("Não foi cadastrado");
        }
        return ResponseEntity.ok(eventos);
    }
    
    @GetMapping("/buscar/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("ID vazio ou invalidoo");
        }
        Optional<Eventos> evento = eventoRepository.findById(id);
        if (evento.isPresent()) {
            return ResponseEntity.ok(evento.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Errou no ID");
        }
    }
    
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("ID ERRADO");
        }
        
        Optional<Eventos> eventoExistente = eventoRepository.findById(id);
        if (!eventoExistente.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: Evento com ID " + id + " não encontrado.");
        }
        
        Eventos evento = eventoExistente.get();
        
        Eventos eventoUp = eventoRepository.save(evento);
        return ResponseEntity.ok(eventoUp);
    }
    
    @DeleteMapping("/remover/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Erro de ID");
        }
        
        Optional<Eventos> evento = eventoRepository.findById(id);
        if (evento.isPresent()) {
            eventoRepository.deleteById(id);
            return ResponseEntity.ok("Sem sucesso com esse ID");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro de ID de novo");
        }
    }
    
    @PatchMapping("/encerrar/{id}")
    public ResponseEntity<?> encerrar(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Erro de ID");
        }
        
        Optional<Eventos> evento = eventoRepository.findById(id);
        if (evento.isPresent()) {
            Eventos eventoParaEncerrar = evento.get();
            eventoParaEncerrar.setStatus("ENCERRADO");
            Eventos eventoEncerrado = eventoRepository.save(eventoParaEncerrar);
            return ResponseEntity.ok("Finalizado");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro de evento");
        }
    }
   
    @GetMapping("/abertos")
    public ResponseEntity<?> filtrarAbertos() {
        List<Eventos> eventosAbertos = eventoRepository.findByStatus("ABERTO");
        if (eventosAbertos.isEmpty()) {
            return ResponseEntity.ok("Nada aberto");
        }
        return ResponseEntity.ok(eventosAbertos);
    }
    
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<?> filtrarPorCategoria(@PathVariable String categoria) {
        if (categoria == null || categoria.isEmpty()) {
            return ResponseEntity.badRequest().body("Categoria vazia");
        }        
        List<Eventos> eventos = eventoRepository.findByCategoria(categoria);
        if (eventos.isEmpty()) {
            return ResponseEntity.ok("Sem eventos hahaha");
        }
        return ResponseEntity.ok(eventos);
    }
    
    @GetMapping("/organizador/{organizador}")
    public ResponseEntity<?> filtrarPorOrganizador(@PathVariable String organizador) {
        if (organizador == null || organizador.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Sem eventos hahaha");
        }
        
        List<Eventos> eventos = eventoRepository.findByOrganizador(organizador);
        if (eventos.isEmpty()) {
            return ResponseEntity.ok("Sem eventos hahaha");
        }
        return ResponseEntity.ok(eventos);
    }
   
    @GetMapping("/data")
    public ResponseEntity<?> listarPorData() {
        List<Eventos> eventos = eventoRepository.findAbertosOrdenados();
        if (eventos.isEmpty()) {
            return ResponseEntity.ok("Sem eventos hahaha");
        }
        return ResponseEntity.ok(eventos);
    }
}
