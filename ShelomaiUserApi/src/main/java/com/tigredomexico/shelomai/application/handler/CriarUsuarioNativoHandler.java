package com.tigredomexico.shelomai.application.handler;

import com.tigredomexico.shelomai.application.command.criar.CriarUsuarioNativoCommand;
import com.tigredomexico.shelomai.application.mediator.RequestHandler;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Handler para criação de usuário nativo.
 */
@ApplicationScoped
public class CriarUsuarioNativoHandler implements RequestHandler<CriarUsuarioNativoCommand, Void> {

    @Override
    public Void handle(CriarUsuarioNativoCommand request) {
        return null;
    }
}
