package com.tigredomexico.shelomai.application.command.criar;

import com.tigredomexico.shelomai.application.mediator.Request;

/**
 * Comando para criar um novo usuário nativo (não logado com redes sociais).
 */
public class CriarUsuarioNativoCommand implements Request<Void> {
    private final String nome;
    private final String email;

    public CriarUsuarioNativoCommand(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
