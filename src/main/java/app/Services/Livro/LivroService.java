package app.Services.Livro;

import app.DTO.Livro.LivroDTO;
import app.Models.Categoria.Categoria;
import app.Models.Livro.Livro;
import app.Models.Usuario.Usuario;
import app.Repositories.Categoria.CategoriaRepository;
import app.Repositories.Livro.LivroRepository;
import app.Repositories.Usuario.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LivroService {

    private LivroRepository livroRepository;
    private UsuarioRepository usuarioRepository;
    private CategoriaRepository categoriaRepository;

    public LivroService(LivroRepository livroRepository, UsuarioRepository usuarioRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public ResponseEntity<?> findAll(String titulo) {
        if(titulo == null || titulo.isBlank()){
            return ResponseEntity.ok(livroRepository
                    .findByAtivoAndTrocado(true, false)
                    .stream()
                    .map(LivroDTO::new)
                    .toList()
            );
        }
        return ResponseEntity.ok(livroRepository
                .findByAtivoAndTrocadoAndTituloContainingIgnoreCase(true, false, titulo)
                .stream()
                .map(LivroDTO::new)
                .toList()
        );
    }

    public ResponseEntity<?> findByUuid(UUID uuid){
        return this.livroRepository
                .findByUuid(uuid)
                .map(record -> ResponseEntity.ok().body(new LivroDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findById(Long id){
        return this.livroRepository
                .findById(id)
                .map(record -> ResponseEntity.ok().body(new LivroDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findByUsuarioId(UUID usuarios_uuid){
        Optional<Usuario> usuario = this.usuarioRepository.findByUuid(usuarios_uuid);

        return ResponseEntity.ok(this.livroRepository
                .findByUsuarioIdAndTrocadoAndAtivo(usuario.get().getId(), false, true)
                .stream()
                .map(LivroDTO::new)
                .toList()
        );
    }

    public ResponseEntity<?> findByUsuarioIdAndTrocado(UUID usuarios_uuid){
        Optional<Usuario> usuario = this.usuarioRepository.findByUuid(usuarios_uuid);

        return ResponseEntity.ok(this.livroRepository
                .findByUsuarioIdAndTrocado(usuario.get().getId(), true)
                .stream()
                .map(LivroDTO::new)
                .toList()
        );
    }

    public ResponseEntity<?> create(Livro livro) {
        Categoria categoria = categoriaRepository
                .findByUuid(livro.getCategoria().getUuid())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        Usuario usuario = usuarioRepository
                .findByUuid(livro.getUsuario().getUuid())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        livro.setCategoria(categoria);
        livro.setUsuario(usuario);

        return ResponseEntity.ok(new LivroDTO(
            this.livroRepository.save(livro)
        ));
    }

    public ResponseEntity<?> update(UUID uuid, Livro livro) {
        Categoria categoria = categoriaRepository
                .findByUuid(livro.getCategoria().getUuid())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        return this.livroRepository
                .findByUuid(uuid)
                .map(record -> {

                    record.setTitulo(livro.getTitulo());
                    record.setAutor(livro.getAutor());
                    record.setPaginas(livro.getPaginas());
                    record.setCategoria(categoria);
                    record.setDescricao(livro.getDescricao());
                    record.setEstado(livro.getEstado());
                    record.setTrocado(livro.getTrocado());
                    record.setAtivo(livro.getAtivo());

                    return ResponseEntity.ok().body(new LivroDTO(
                        this.livroRepository.save(record)
                    ));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> updateExchange(UUID uuid) {
        return this.livroRepository
                .findByUuid(uuid)
                .map(record -> {

                    record.setTrocado(true);

                    return ResponseEntity.ok().body(new LivroDTO(
                            this.livroRepository.save(record)
                    ));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> updateImage(UUID uuid, String image) {
        return this.livroRepository
                .findByUuid(uuid)
                .map(record -> {

                    record.setImagem(image);

                    return ResponseEntity.ok().body(new LivroDTO(
                            this.livroRepository.save(record)
                    ));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> delete(UUID uuid) {
        return this.livroRepository
                .findByUuid(uuid)
                .map(record -> {
                    record.setAtivo(false);

                    Livro update  = this.livroRepository.save(record);
                    return ResponseEntity.ok().body(true);
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
