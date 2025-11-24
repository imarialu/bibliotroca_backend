package app.DTO.Usuario;

import app.Models.Usuario.Usuario;
import app.Models.Usuario.UsuarioRole;

import java.sql.Timestamp;
import java.util.UUID;

public record UsuarioDTO(
        UUID uuid,
        String login,
        String nome,
        String email,
        String telefone,
        UsuarioRole role,
        String icone,
        Boolean ativo,
        Timestamp created_at,
        Timestamp updated_at
){
    public UsuarioDTO(Usuario usuario){
        this(
            usuario.getUuid(),
            usuario.getLogin(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getTelefone(),
            usuario.getRole(),
            usuario.getIcone(),
            usuario.getAtivo(),
            usuario.getCreated_at(),
            usuario.getUpdated_at()
        );
    }
}
