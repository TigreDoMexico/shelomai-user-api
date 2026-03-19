package com.tigredomexico.shelomai.mapper;

import com.tigredomexico.shelomai.application.command.criar.CriarUsuarioNativoCommand;
import com.tigredomexico.shelomai.resource.request.CriarUsuarioNativoRequest;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioMapperTest {

    private final UsuarioMapper mapper = Mappers.getMapper(UsuarioMapper.class);

    @Test
    void testDeveMapearRequestParaCommand() {
        // Arrange
        CriarUsuarioNativoRequest request = new CriarUsuarioNativoRequest();
        request.name = "David";
        request.email = "david@email.com";

        // Act
        CriarUsuarioNativoCommand command = mapper.toCommand(request);

        // Assert
        assertEquals("David", command.getNome());
        assertEquals("david@email.com", command.getEmail());
    }
}
