package app.DTO.Endereco;

import app.DTO.Usuario.UsuarioDTO;
import app.Models.Endereco.Endereco;
import app.Models.Usuario.Usuario;

import java.sql.Timestamp;
import java.util.UUID;

public record EnderecoDTO(
        UUID uuid,
        String rua,
        String bairro,
        String numero,
        String complemento,
        String cidade,
        String cep,
        UsuarioDTO usuario,
        Boolean ativo,
        Timestamp created_at,
        Timestamp updated_at
) {
    public EnderecoDTO(Endereco endereco){
        this(
                endereco.getUuid(),
                endereco.getRua(),
                endereco.getBairro(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getCidade(),
                endereco.getCep(),
                new UsuarioDTO(endereco.getUsuario()),
                endereco.getAtivo(),
                endereco.getCreated_at(),
                endereco.getUpdated_at()
        );
    };

}
