package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.Venda;
import com.autobots.automanager.repositorios.RepositorioVenda;

@RestController
@RequestMapping("/vendas")
public class ControleVenda {

    @Autowired
    private RepositorioVenda repositorio;

    @GetMapping
    public List<Venda> obterVendas() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Venda> obterVenda(@PathVariable Long id) {
        return repositorio.findById(id);
    }

    @PostMapping
    public Venda cadastrarVenda(@RequestBody Venda venda) {
        return repositorio.save(venda);
    }

    @PutMapping("/{id}")
    public Venda atualizarVenda(@PathVariable Long id, @RequestBody Venda venda) {
        venda.setId(id);
        return repositorio.save(venda);
    }

    @DeleteMapping("/{id}")
    public void excluirVenda(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}