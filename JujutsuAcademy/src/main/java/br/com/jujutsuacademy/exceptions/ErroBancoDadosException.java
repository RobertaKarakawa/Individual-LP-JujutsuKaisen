package br.com.jujutsuacademy.exceptions;

public class ErroBancoDadosException extends RuntimeException {
    public ErroBancoDadosException(String mensagem) {
        super(mensagem);
    }
}
