package com.ironberg.controller;

import com.ironberg.model.Aluno;
import com.ironberg.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class alunoController {

    @Autowired
    private AlunoService alunoService;

    // Unificado: apenas um método GET principal para listar alunos usando o Service
    @GetMapping
    public ResponseEntity<List<Aluno>> listarTodos() {
        return ResponseEntity.ok(alunoService.listarAlunos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(alunoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Aluno> criarAluno(@Valid @RequestBody Aluno aluno) {
        Aluno salvo = alunoService.criarAluno(aluno);
        return ResponseEntity.status(201).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @Valid @RequestBody Aluno aluno) {
        Aluno atualizado = alunoService.atualizar(id, aluno);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<String> verificarMatricula(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno.getMatriculaAtiva()) {
            return ResponseEntity.ok("Matricula_Ativa"); // Corrigido de "Matricula_atualizada" para "Matricula_Ativa" para fazer mais sentido
        }

        return ResponseEntity.ok("Matricula_Inativa");
    }
}