package org.example.falloutapi.controller;


import org.example.falloutapi.model.Faccao;
import org.example.falloutapi.service.FaccaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faccoes")
public class FaccaoController {

    private final FaccaoService faccaoService;

    public FaccaoController(FaccaoService faccaoService) {
        this.faccaoService = faccaoService;
    }

    @GetMapping
    public ResponseEntity<List<Faccao>> listarTodas() {
        return ResponseEntity.ok(faccaoService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Faccao> buscarPorId(@PathVariable Long id) {
        return faccaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Faccao> cadastrar(@RequestBody Faccao faccao) {
        Faccao salva = faccaoService.salvar(faccao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faccao> atualizar(@PathVariable Long id, @RequestBody Faccao faccao) {
        try {
            Faccao atualizada = faccaoService.atualizar(id, faccao);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            faccaoService.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
