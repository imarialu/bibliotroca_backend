package app.Controllers.Livro;

import java.util.List;
import java.util.UUID;

import app.Services.Infra.FileStorageService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.transaction.Transactional;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import app.Models.Livro.Livro;
import app.Services.Livro.LivroService;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/books")
public class LivroController {

    private LivroService livroService;
    private FileStorageService fileStorageService;

    public LivroController(LivroService livroService,  FileStorageService fileStorageService) {
        this.livroService = livroService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public ResponseEntity<?> index(@RequestParam(required = false) String titulo) {
        return livroService.findAll(titulo);
    }

    @GetMapping(path = {"/{uuid}"})
    public ResponseEntity<?> findByUuid(@PathVariable UUID uuid){
        return this.livroService.findByUuid(uuid);
    }

    @GetMapping(path = {"/user/{user_uuid}"})
    public ResponseEntity<?> findByUserId(@PathVariable UUID user_uuid){
        return this.livroService.findByUsuarioId(user_uuid);
    }

    @GetMapping(path = {"/user/{user_uuid}/exchanges"})
    public ResponseEntity<?> findByUserIdAndExchange(@PathVariable UUID user_uuid){
        return this.livroService.findByUsuarioIdAndTrocado(user_uuid);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Transactional
    public ResponseEntity<?> create(@RequestPart("livro") String livroJson, @RequestPart("imagem") MultipartFile imagem) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        Livro livro = mapper.readValue(livroJson, Livro.class);

        livro.setImagem(this.fileStorageService.uploadFile(imagem));

        return this.livroService.create(livro);
    }

    @PutMapping(value = "/{uuid}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable UUID uuid, @RequestBody Livro livro) {
        return this.livroService.update(uuid, livro);
    }

    @PostMapping(value = "/{uuid}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Transactional
    public ResponseEntity<?> updateImage(@PathVariable UUID uuid, @RequestPart("imagem") MultipartFile imagem) throws JsonProcessingException {
        String file = this.fileStorageService.uploadFile(imagem);

        return this.livroService.updateImage(uuid, file);
    }

    @PutMapping(value = "/{uuid}/set-exchange")
    @Transactional
    public ResponseEntity<?> updateExchange(@PathVariable UUID uuid) {
        return this.livroService.updateExchange(uuid);
    }

    @PutMapping(value = "/{uuid}/delete")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable UUID uuid) {
        return this.livroService.delete(uuid);
    }

}
