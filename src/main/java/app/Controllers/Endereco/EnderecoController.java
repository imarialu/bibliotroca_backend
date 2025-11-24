package app.Controllers.Endereco;

import java.util.List;
import java.util.UUID;

import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.Models.Endereco.Endereco;
import app.Services.Endereco.EnderecoService;

@RestController
@RequestMapping("/address")
public class EnderecoController {

    private EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    @GetMapping
    public ResponseEntity<?> index() {
        return enderecoService.findAll();
    }

    @GetMapping(path = {"/{uuid}"})
    public ResponseEntity<?> findByUuid(@PathVariable UUID uuid){
        return this.enderecoService.findByUuid(uuid);
    }

    @GetMapping(path = {"/user/{user_uuid}"})
    public ResponseEntity<?> findByUserId(@PathVariable UUID user_uuid){
        return this.enderecoService.findByUsuarioId(user_uuid);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> create(@RequestBody Endereco endereco) {
        return this.enderecoService.create(endereco);
    }

    @PutMapping(value = "/{uuid}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable UUID uuid, @RequestBody Endereco endereco) {
        return this.enderecoService.update(uuid, endereco);
    }

    @PutMapping(value = "/{uuid}/delete")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable UUID uuid) {
        return this.enderecoService.delete(uuid);
    }

}
