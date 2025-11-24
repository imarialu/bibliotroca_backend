package app.Repositories.Livro;

import aj.org.objectweb.asm.commons.Remapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import app.Models.Livro.Livro;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface LivroRepository  extends JpaRepository <Livro, Long>, JpaSpecificationExecutor<Livro> {

    Optional<Livro> findByUuid(UUID uuid);

    List<Livro> findByAtivoAndTrocadoAndTituloContainingIgnoreCase(Boolean ativo, Boolean trocado, String titulo);

    List<Livro> findByAtivo(Boolean ativo);

    List<Livro> findByAtivoAndTrocado(Boolean ativo, Boolean trocado);

    List<Livro> findByUsuarioId(Long usuarios_id);

    List<Livro> findByUsuarioIdAndTrocado(Long id, Boolean trocado);

    List<Livro> findByUsuarioIdAndTrocadoAndAtivo(Long id, Boolean trocado, Boolean ativo);

}