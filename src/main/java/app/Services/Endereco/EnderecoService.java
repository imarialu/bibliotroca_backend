package app.Services.Endereco;

import app.DTO.Endereco.EnderecoDTO;
import app.DTO.Livro.LivroDTO;
import app.Models.Endereco.Endereco;
import app.Models.Usuario.Usuario;
import app.Repositories.Endereco.EnderecoRepository;
import app.Repositories.Usuario.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EnderecoService {

    private EnderecoRepository enderecoRepository;
    private UsuarioRepository usuarioRepository;

    public EnderecoService(EnderecoRepository enderecoRepository, UsuarioRepository usuarioRepository) {
        this.enderecoRepository = enderecoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(this.enderecoRepository
                .findAll()
                .stream()
                .map(EnderecoDTO::new)
                .toList());
    }

    public ResponseEntity<?> findByUuid(UUID uuid){
        return this.enderecoRepository
                .findByUuid(uuid)
                .map(record -> ResponseEntity.ok().body(new EnderecoDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findById(Long id){
        return this.enderecoRepository
                .findById(id)
                .map(record -> ResponseEntity.ok().body(new EnderecoDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findByUsuarioId(UUID usuarios_uuid){
        Optional<Usuario> usuario = this.usuarioRepository.findByUuid(usuarios_uuid);

        return ResponseEntity.ok(this.enderecoRepository
                .findByUsuarioId(usuario.get().getId())
                .stream()
                .map(EnderecoDTO::new)
                .toList()
        );
    }

    public ResponseEntity<?> create(Endereco endereco) {
        Usuario usuario = usuarioRepository
                .findById(endereco.getUsuario().getId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        endereco.setUsuario(usuario);

        return ResponseEntity.ok(new EnderecoDTO(
            this.enderecoRepository.save(endereco)
        ));
    }

    public ResponseEntity<?> update(UUID uuid, Endereco endereco) {
        return this.enderecoRepository
                .findByUuid(uuid)
                .map(record -> {

                    record.setRua(endereco.getRua());
                    record.setBairro(endereco.getBairro());
                    record.setNumero(endereco.getNumero());
                    record.setComplemento(endereco.getComplemento());
                    record.setCidade(endereco.getCidade());
                    record.setCep(endereco.getCep());
                    record.setAtivo(endereco.getAtivo());

                    return ResponseEntity.ok().body(new EnderecoDTO(
                        this.enderecoRepository.save(record)
                    ));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> delete(UUID uuid) {
        return this.enderecoRepository
                .findByUuid(uuid)
                .map(record -> {
                    record.setAtivo(false);

                    Endereco update  = this.enderecoRepository.save(record);
                    return ResponseEntity.ok().body(true);
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
