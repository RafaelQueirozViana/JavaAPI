package com.ironberg.service;

import com.ironberg.exception.AlunoNotFoundException;
import com.ironberg.exception.CpfJaCadastradoException;
import com.ironberg.model.Aluno;
import com.ironberg.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno criarAluno(Aluno aluno) {

        if (alunoRepository.existsByCpf(aluno.getCpf())) {
            throw new CpfJaCadastradoException("O CPF " + aluno.getCpf() + " já está cadastrado.");
        }
        return alunoRepository.save(aluno);
    }

    public Aluno atualizar(Long id, Aluno aluno) {

        Aluno alunoExist = alunoRepository.findById(id)
                .orElseThrow(() -> new AlunoNotFoundException(id));


        if (!alunoExist.getCpf().equals(aluno.getCpf())) {
            boolean cpfJaExiste = alunoRepository.existsByCpf(aluno.getCpf());
            if (cpfJaExiste) {
                throw new CpfJaCadastradoException("O CPF já está cadastrado em outro usuário");
            }
        }


        alunoExist.setNome(aluno.getNome());
        alunoExist.setCpf(aluno.getCpf());
        alunoExist.setDtNascimento(aluno.getDtNascimento());
        alunoExist.setPlano(aluno.getPlano());
        alunoExist.setMatriculaAtiva(aluno.getMatriculaAtiva());


        return alunoRepository.save(alunoExist);
    }

    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new AlunoNotFoundException(id));
    }

    public void deletar(Long id) {

        alunoRepository.findById(id)
                .orElseThrow(() -> new AlunoNotFoundException(id));

        alunoRepository.deleteById(id);
    }
}
