package com.fedemoda.catalog.repositories;

import com.fedemoda.catalog.models.entities.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {

  List<Categoria> findAll();

  Optional<Categoria> findById(Long id);

  Optional<Categoria> findByNombre(String nombre);

  Categoria save(Categoria categoria);

  void delete(Categoria categoria);

}
