package com.fedemoda.catalog.repositories.inmemory;

import com.fedemoda.catalog.models.entities.Producto;
import com.fedemoda.catalog.repositories.ProductoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryProductoRepository implements ProductoRepository {

  private final List<Producto> productos = new ArrayList<>();
  //TODO id

  @Override
  public List<Producto> findAll() {
    return new ArrayList<>(productos);
  }

  @Override
  public Optional<Producto> findById(Long id) {
    return productos.stream()
        .filter(producto -> producto.getId().equals(id))
        .findFirst();
  }

  @Override
  public Optional<Producto> findByName(String nombre) {
    return productos.stream()
        .filter(producto ->
            producto.getNombre().equalsIgnoreCase(nombre))
        .findFirst();
  }

  @Override
  public List<Producto> findByCategoria(Long categoriaId) {

    return productos.stream()
        .filter(producto ->
            producto.getCategoria() != null
                && producto.getCategoria().getId().equals(categoriaId))
        .toList();
  }

  @Override
  public Producto save(Producto producto) {

    if (producto.getId() == null) {
      //producto.setId(nextId++);
      productos.add(producto);
      return producto;
    }

    delete(producto);
    productos.add(producto);
    return producto;
  }

  @Override
  public void delete(Producto producto) {

    if (producto.getId() == null) {
      return;
    }

    productos.removeIf(p -> p.getId().equals(producto.getId()));
  }

}
