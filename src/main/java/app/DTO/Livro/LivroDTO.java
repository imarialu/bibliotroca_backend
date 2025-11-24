package app.DTO.Livro;

import app.DTO.Categoria.CategoriaDTO;
import app.DTO.Usuario.UsuarioDTO;
import app.Models.Livro.Livro;

import java.sql.Timestamp;
import java.util.UUID;

public record LivroDTO(
        UUID uuid,
        String titulo,
        String autor,
        Integer paginas,
        CategoriaDTO categoria,
        String descricao,
        Boolean trocado,
        Livro.Estado estado,
        UsuarioDTO usuario,
        String imagem,
        Boolean ativo,
        Timestamp created_at,
        Timestamp updated_at
) {
    public LivroDTO(Livro livro){
        this(
                livro.getUuid(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getPaginas(),
                new CategoriaDTO(livro.getCategoria()),
                livro.getDescricao(),
                livro.getTrocado(),
                livro.getEstado(),
                new UsuarioDTO(livro.getUsuario()),
                livro.getImagem(),
                livro.getAtivo(),
                livro.getCreated_at(),
                livro.getUpdated_at()
        );
    };

}
