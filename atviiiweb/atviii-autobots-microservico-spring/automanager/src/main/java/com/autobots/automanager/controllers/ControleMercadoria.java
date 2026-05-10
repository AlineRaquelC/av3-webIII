package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.Mercadoria;
import com.autobots.automanager.repositorios.RepositorioMercadoria;

@RestController
@RequestMapping("/mercadorias")
public class ControleMercadoria {

    @Autowired
    private RepositorioMercadoria repositorio;

    @GetMapping
    public List<Mercadoria> obterMercadorias() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Mercadoria> obterMercadoria(@PathVariable Long id) {
        return repositorio.findById(id);
    }

    @PostMapping
    public Mercadoria cadastrarMercadoria(@RequestBody Mercadoria mercadoria) {
        return repositorio.save(mercadoria);
    }

    @PutMapping("/{id}")
    public Mercadoria atualizarMercadoria(@PathVariable Long id, @RequestBody Mercadoria mercadoria) {
        mercadoria.setId(id);
        return repositorio.save(mercadoria);
    }

    @DeleteMapping("/{id}")
    public void excluirMercadoria(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}
