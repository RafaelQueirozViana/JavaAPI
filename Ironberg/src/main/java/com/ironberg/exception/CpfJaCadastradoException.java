package com.ironberg.exception;

public class CpfJaCadastradoException extends RuntimeException {
    public CpfJaCadastradoException(String cpf) {
        super("CPF Já cadastrado" + cpf);

    }
}
