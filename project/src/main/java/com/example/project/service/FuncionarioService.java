package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.Funcionario;
import com.example.project.model.Projeto;
import com.example.project.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public void adicionar(Funcionario funcionario) {
        if (funcionario.getNome() == null) {
            throw new RuntimeException("Nome obrigatório");
        }
        funcionarioRepository.save(funcionario);
    }

    public List<Projeto> buscarProjetos(Integer id) {
        return funcionarioRepository.buscarProjetosDoFuncionario(id);
    }
}
