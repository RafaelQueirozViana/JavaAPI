package com.ironberg.repository;

import com.ironberg.model.Aluno;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface AlunoRepository extends  JpaRepository<Aluno, Long> {
    boolean existsByCpf(String cpf);
}
