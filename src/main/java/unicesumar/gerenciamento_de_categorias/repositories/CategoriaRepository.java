package unicesumar.gerenciamento_de_categorias.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.gerenciamento_de_categorias.models.CategoriaModel;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
}
