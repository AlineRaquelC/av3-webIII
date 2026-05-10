package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.Servico;
import com.autobots.automanager.repositorios.RepositorioServico;

@RestController
@RequestMapping("/servicos")
public class ControleServico {

    @Autowired
    private RepositorioServico repositorio;

    @GetMapping
    public List<Servico> obterServicos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Servico> obterServico(@PathVariable Long id) {
        return repositorio.findById(id);
    }

    @PostMapping
    public Servico cadastrarServico(@RequestBody Servico servico) {
        return repositorio.save(servico);
    }

    @PutMapping("/{id}")
    public Servico atualizarServico(@PathVariable Long id, @RequestBody Servico servico) {
        servico.setId(id);
        return repositorio.save(servico);
    }

    @DeleteMapping("/{id}")
    public void excluirServico(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}
