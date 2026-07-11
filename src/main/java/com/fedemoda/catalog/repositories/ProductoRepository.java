package com.fedemoda.catalog.repositories;

import com.fedemoda.catalog.models.entities.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository {

  List<Producto> findAll();

  List<Producto> findByCategoria(Long categoriaId);

  Optional<Producto> findById(Long id);

  Optional<Producto> findByName(String nombre);

  Producto save(Producto producto);

  void delete(Producto producto);

}
