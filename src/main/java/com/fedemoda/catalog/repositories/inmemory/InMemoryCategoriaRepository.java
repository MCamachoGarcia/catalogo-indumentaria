package com.fedemoda.catalog.repositories.inmemory;

import com.fedemoda.catalog.models.entities.Categoria;
import com.fedemoda.catalog.repositories.CategoriaRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCategoriaRepository implements CategoriaRepository {

  private final List<Categoria> categorias = new ArrayList<>();
  //private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

  @Override
  public List<Categoria> findAll() {
    return new ArrayList<>(categorias);
  }

  @Override
  public Optional<Categoria> findById(Long id) {
    return categorias.stream()
        .filter(categoria -> categoria.getId().equals(id))
        .findFirst();
  }

  @Override
  public Optional<Categoria> findByNombre(String nombre) {
    return categorias.stream()
        .filter(categoria ->
            categoria.getNombre().equalsIgnoreCase(nombre))
        .findFirst();
  }

  @Override
  public Categoria save(Categoria categoria) {

    if (categoria.getId() == null) {
      //categoria.setId(generadorId.siguiente());
      categorias.add(categoria);
      return categoria;
    }

    delete(categoria);
    categorias.add(categoria);
    return categoria;
  }

  @Override
  public void delete(Categoria categoria) {

    if (categoria.getId() == null) {
      return;
    }

    categorias.removeIf(c -> c.getId().equals(categoria.getId()));
  }

}
