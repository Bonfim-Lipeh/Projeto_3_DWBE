package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.model.Projeto;
import com.example.project.service.ProjetoService;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService service;

    @PostMapping
    public void adicionar(@RequestBody Projeto projeto) {
        service.adicionar(projeto);
    }

    @GetMapping("/{id}")
    public Projeto buscar(@PathVariable Integer id) {

        return service.buscarPorId(id);
    }

    @PostMapping("/{idProjeto}/funcionarios/{idFuncionario}")
    public void vincular(@PathVariable Integer idProjeto, @PathVariable Integer idFuncionario) {
        service.vincularFuncionario(idProjeto, idFuncionario);
    }

    @GetMapping
    public List<Projeto> listar() {
        return service.listarTodos();
    }
}

