package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.autobots.automanager.entitades.Veiculo;
import com.autobots.automanager.repositorios.RepositorioVeiculo;

@RestController
@RequestMapping("/veiculos")
public class ControleVeiculo {

    @Autowired
    private RepositorioVeiculo repositorio;

    @GetMapping
    public List<Veiculo> obterVeiculos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Veiculo> obterVeiculo(@PathVariable Long id) {
        return repositorio.findById(id);
    }

    @PostMapping
    public Veiculo cadastrarVeiculo(@RequestBody Veiculo veiculo) {
        return repositorio.save(veiculo);
    }

    @PutMapping("/{id}")
    public Veiculo atualizarVeiculo(@PathVariable Long id, 
        @RequestBody Veiculo veiculo) {
        veiculo.setId(id);
        return repositorio.save(veiculo);
    }

    @DeleteMapping("/{id}")
    public void excluirVeiculo(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}