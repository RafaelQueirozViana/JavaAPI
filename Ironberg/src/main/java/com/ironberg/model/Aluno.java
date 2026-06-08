package com.ironberg.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private String matricula;
    @Column(unique = true)
    private String cpf;
    private LocalDate dtNascimento;
    private Boolean matriculaAtiva;
    @Enumerated(EnumType.STRING)
    private Plano plano;
}


