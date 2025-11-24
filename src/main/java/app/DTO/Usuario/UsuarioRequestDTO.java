package app.DTO.Usuario;

import app.Models.Usuario.UsuarioRole;
import org.antlr.v4.runtime.misc.NotNull;

public record UsuarioRequestDTO(
        @NotNull
        String login,

        @NotNull
        String nome,

        @NotNull
        String email,

        @NotNull
        String password,

        @NotNull
        UsuarioRole role,

        String icone,

        Boolean ativo
){}
