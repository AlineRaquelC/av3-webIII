package com.autobots.automanager.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.repositorios.RepositorioUsuario;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.hateoas.EntityModel;

@RestController
@RequestMapping("/usuarios")
public class ControleUsuario {

    @Autowired
    private RepositorioUsuario repositorio;

    @GetMapping
    public List<Usuario> obterUsuarios() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public EntityModel<Usuario> obterUsuario(@PathVariable Long id) {

    Usuario usuario = repositorio.findById(id).orElseThrow();

    return EntityModel.of(usuario,
        linkTo(methodOn(ControleUsuario.class).obterUsuario(id)).withSelfRel(),
        linkTo(methodOn(ControleUsuario.class).obterUsuarios()).withRel("usuarios")
    );
}

    @PostMapping
    public Usuario cadastrarUsuario(@RequestBody Usuario usuario) {
        return repositorio.save(usuario);
    }

    @PutMapping("/{id}")
    public Usuario atualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        usuario.setId(id);
        return repositorio.save(usuario);
    }

    @DeleteMapping("/{id}")
    public void excluirUsuario(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}