package app.DTO.Categoria;

import app.Models.Categoria.Categoria;
import app.Models.Usuario.UsuarioRole;

import java.sql.Timestamp;
import java.util.UUID;

public record CategoriaDTO(
        UUID uuid,
        String nome,
        Boolean ativo,
        Timestamp created_at,
        Timestamp updated_at
) {
    public CategoriaDTO(Categoria categoria){
        this(
            categoria.getUuid(),
            categoria.getNome(),
            categoria.getAtivo(),
            categoria.getCreated_at(),
            categoria.getUpdated_at()
        );
    }
}
