package com.tigredomexico.shelomai.resource;

import com.tigredomexico.shelomai.application.mediator.Mediator;
import com.tigredomexico.shelomai.mapper.UsuarioMapper;
import com.tigredomexico.shelomai.resource.request.CriarUsuarioNativoRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

/**
 * Resource para rotas de usuário.
 */
@Path("/users")
public class UsuarioResource {

    @Inject
    Mediator mediator;

    @Inject
    UsuarioMapper mapper;

    /**
     * Cria um novo usuário nativo, com email e senha.
     * @param request Dados necessários para criar um usuário nativo (sem SSO).
     */
    @POST
    @Path("/native")
    @Consumes(MediaType.APPLICATION_JSON)
    public void criarNovoUsuarioNativo(CriarUsuarioNativoRequest request) {
        mediator.send(mapper.toCommand(request));
    }
}
