package com.example.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.Setor;
import com.example.project.repository.SetorRepository;

@Service
public class SetorService {

    @Autowired
    private SetorRepository setorRepository;

    public void adicionar(Setor setor) {
        if (setor.getNome() == null) {
            throw new RuntimeException("Nome obrigatório");
        }
        setorRepository.save(setor);
    }

    public Setor buscarPorId(Integer id) {
        return setorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));
    }
}
