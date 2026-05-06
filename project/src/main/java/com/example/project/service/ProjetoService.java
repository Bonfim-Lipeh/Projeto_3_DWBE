package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.Funcionario;
import com.example.project.model.Projeto;
import com.example.project.repository.FuncionarioRepository;
import com.example.project.repository.ProjetoRepository;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public void adicionar(Projeto projeto) {
        if (projeto.getDescricao() == null) {
            throw new RuntimeException("Descrição obrigatória");
        }
        projetoRepository.save(projeto);
    }

    public Projeto buscarPorId(Integer id) {
        return projetoRepository.buscarProjetoComFuncionarios(id)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));
    }

    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {
        Projeto projeto = projetoRepository.findById(idProjeto)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        projeto.getFuncionarios().add(funcionario);
        projetoRepository.save(projeto);
    }

    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }
}