package unicesumar.gerenciamento_de_categorias.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unicesumar.gerenciamento_de_categorias.models.CategoriaModel;
import unicesumar.gerenciamento_de_categorias.repositories.CategoriaRepository;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public CategoriaModel criarCategoria(CategoriaModel pedidoModel) {
        return categoriaRepository.save(pedidoModel);
    }

    public List<CategoriaModel> listarCategoriaes() {
        return categoriaRepository.findAll();
    }

    public CategoriaModel listarCategoriaPorId(Long id) {
        return categoriaRepository.findById(id).get();
    }

    public void deletarCategoriaPorId(Long id) {
        categoriaRepository.deleteById(id);
    }
}
