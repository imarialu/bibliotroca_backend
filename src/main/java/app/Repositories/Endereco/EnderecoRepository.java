package app.Repositories.Endereco;

import aj.org.objectweb.asm.commons.Remapper;
import app.Models.Livro.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.Models.Endereco.Endereco;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface EnderecoRepository  extends JpaRepository <Endereco, Long>{

    Optional<Endereco> findByUuid(UUID uuid);

    List<Endereco> findByUsuarioId(Long usuarios_id);

}