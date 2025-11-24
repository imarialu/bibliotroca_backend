package app.Repositories.Categoria;

import aj.org.objectweb.asm.commons.Remapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.Models.Categoria.Categoria;

import java.util.UUID;
import java.util.Optional;

@Repository
public interface CategoriaRepository  extends JpaRepository <Categoria, Long>{

    Optional<Categoria> findByUuid(UUID uuid);

}