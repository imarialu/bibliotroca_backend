package app.Controllers.Usuario;

import java.util.UUID;

import app.DTO.Usuario.UsuarioPasswordDTO;
import app.Models.Usuario.Usuario;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.transaction.Transactional;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import app.Services.Infra.FileStorageService;

import app.Services.Usuario.UsuarioService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/users")
public class UsuarioController {

    private UsuarioService usuarioService;
    private FileStorageService fileStorageService;

    public UsuarioController(UsuarioService usuarioService, FileStorageService fileStorageService) {
        this.usuarioService = usuarioService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public ResponseEntity<?> index() {
        return usuarioService.findAll();
    }

    @GetMapping(path = {"/{uuid}"})
    public ResponseEntity<?> findByUuid(@PathVariable UUID uuid){
        return this.usuarioService.findByUuid(uuid);
    }

    @GetMapping(path = {"/me"})
    public ResponseEntity<?> userPerfil(@AuthenticationPrincipal UserDetails userDetails){
        return this.usuarioService.userPerfil(userDetails);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> create(@RequestBody Usuario usuario) {
        return this.usuarioService.create(usuario);
    }

    @PutMapping(value = "/{uuid}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable UUID uuid, @RequestBody Usuario usuario) {
        return this.usuarioService.update(uuid, usuario);
    }

    @PutMapping(value = "/{uuid}/password")
    @Transactional
    public ResponseEntity<?> updatePassword(@PathVariable UUID uuid, @RequestBody UsuarioPasswordDTO password) {
        return this.usuarioService.updatePassword(uuid, password);
    }

    @PostMapping(value = "/{uuid}/icon", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Transactional
    public ResponseEntity<?> updateImage(@PathVariable UUID uuid, @RequestPart("icone") MultipartFile imagem) throws JsonProcessingException {
        String file = this.fileStorageService.uploadFile(imagem);

        return this.usuarioService.updateIcon(uuid, file);
    }

    @PutMapping(value = "/{uuid}/delete")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable UUID uuid) {
        return this.usuarioService.delete(uuid);
    }

}
