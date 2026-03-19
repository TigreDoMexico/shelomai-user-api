package com.tigredomexico.shelomai.mapper;

import com.tigredomexico.shelomai.application.command.criar.CriarUsuarioNativoCommand;
import com.tigredomexico.shelomai.resource.request.CriarUsuarioNativoRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper para entidade de usuário.
 */
@Mapper(componentModel = "cdi")
public interface UsuarioMapper {

    /**
     * Converte um request em um command.
     * @param request request enviada pelo cliente.
     * @return command com os dados do usuário.
     */
    @Mapping(source = "name", target = "nome")
    CriarUsuarioNativoCommand toCommand(CriarUsuarioNativoRequest request);
}
