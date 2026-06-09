package com.ironberg.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = " O cpf é obrigatório")
    @Column(unique = true)
    private String cpf;





    @NotNull(message = "a data de nascimento é obrigatório")
    private LocalDate dtNascimento;

    @NotNull(message = "a matricula ativa é obrigatório")
    private Boolean matriculaAtiva;

    @NotNull(message = "o plano é obrigatório")
    @Enumerated(EnumType.STRING)
    private Plano plano;
}


