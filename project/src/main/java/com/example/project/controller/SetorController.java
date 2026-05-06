package com.example.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.model.Setor;
import com.example.project.service.SetorService;

@RestController
@RequestMapping("/setores")
public class SetorController {

    @Autowired
    private SetorService service;

    @PostMapping
    public void adicionar(@RequestBody Setor setor) {
        service.adicionar(setor);
    }

    @GetMapping("/{id}")
    public Setor buscar(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }
}
