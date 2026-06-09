package com.ironberg.controller;

import com.ironberg.model.Aluno;
import com.ironberg.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Endpoints de gerenciamento de alunos da academia")
public class alunoController {

    @Autowired
    private AlunoService alunoService;



    @GetMapping
    @Operation(summary = "Listar todos os alunos", description = "Retorna uma lista completa de alunos cadastrados")
    public ResponseEntity<List<Aluno>> listarTodos() {
        return ResponseEntity.ok(alunoService.listarAlunos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por id", description = "Busca um aluno na academia por id")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(alunoService.buscarPorId(id));
    }

    @Operation(summary = "Cadastrar novos alunos", description = "Cadastra um aluno na academia")
    @PostMapping
    @ApiResponse(responseCode = "200", description = "Retorna o aluno salvo")
    @ApiResponse(responseCode = "409", description = "CPF já cadastrado")
    public ResponseEntity<Aluno> criarAluno(@Valid @RequestBody Aluno aluno) {
        Aluno salvo = alunoService.criarAluno(aluno);
        return ResponseEntity.status(201).body(salvo);
    }

    @Operation(summary = "Atualizar dados de um aluno", description = "Atualiza o dado de um aluno por id")
    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @Valid @RequestBody Aluno aluno) {
        Aluno atualizado = alunoService.atualizar(id, aluno);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar dados de um aluno", description = "Deleta o dado de um aluno por id")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/status")
    @Operation(summary = "Exibir o status da matrícula de um aluno", description = "Exibir o status da matrícula de um aluno através do id")
    public ResponseEntity<String> verificarMatricula(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno.getMatriculaAtiva()) {
            return ResponseEntity.ok("Matricula_Ativa"); // Corrigido de "Matricula_atualizada" para "Matricula_Ativa" para fazer mais sentido
        }

        return ResponseEntity.ok("Matricula_Inativa");
    }
}