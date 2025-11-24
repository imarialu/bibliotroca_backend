package app.Services.Categoria;

import app.DTO.Categoria.CategoriaDTO;
import app.Models.Categoria.Categoria;
import app.Repositories.Categoria.CategoriaRepository;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoriaService {

    private CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(this.categoriaRepository
                .findAll()
                .stream()
                .map(CategoriaDTO::new)
                .toList());
    }

    public ResponseEntity<?> findByUuid(UUID uuid){
        return this.categoriaRepository
                .findByUuid(uuid)
                .map(record -> ResponseEntity.ok().body(new CategoriaDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> findById(Long id){
        return this.categoriaRepository
                .findById(id)
                .map(record -> ResponseEntity.ok().body(new CategoriaDTO(record)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(Categoria categoria) {
        return ResponseEntity.ok(new CategoriaDTO(
                this.categoriaRepository.save(categoria)
        ));
    }

    public ResponseEntity<?> update(UUID uuid, Categoria categoria) {
        return this.categoriaRepository
                .findByUuid(uuid)
                .map(record -> {
                    record.setNome(categoria.getNome());
                    record.setAtivo(categoria.getAtivo());

                    Categoria update  = this.categoriaRepository.save(record);
                    return ResponseEntity.ok().body(new CategoriaDTO(update));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> delete(UUID uuid) {
        return this.categoriaRepository
                .findByUuid(uuid)
                .map(record -> {
                    record.setAtivo(false);

                    Categoria update  = this.categoriaRepository.save(record);
                    return ResponseEntity.ok().body(true);
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
