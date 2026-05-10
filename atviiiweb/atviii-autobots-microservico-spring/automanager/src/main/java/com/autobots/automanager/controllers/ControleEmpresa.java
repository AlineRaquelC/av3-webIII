package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.Empresa;
import com.autobots.automanager.repositorios.RepositorioEmpresa;


@RestController
@RequestMapping("/empresas")
public class ControleEmpresa {

    @Autowired
    private RepositorioEmpresa repositorio;

   @GetMapping
    public List<Empresa> obterEmpresas() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Empresa> obterEmpresa(@PathVariable Long id) {
        return repositorio.findById(id);
    }

    @PostMapping
    public Empresa cadastrarEmpresa(@RequestBody Empresa empresa) {
        return repositorio.save(empresa);
    }

    @PutMapping("/{id}")
    public Empresa atualizarEmpresa(
            @PathVariable Long id,
            @RequestBody Empresa empresaAtualizada) {

        empresaAtualizada.setId(id);

        return repositorio.save(empresaAtualizada);
    }

    @DeleteMapping("/{id}")
    public void deletarEmpresa(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}