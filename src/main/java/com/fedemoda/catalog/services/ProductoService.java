package com.fedemoda.catalog.services;

import com.fedemoda.catalog.dtos.ProductoCreateRequest;
import com.fedemoda.catalog.dtos.ProductoResponse;
import com.fedemoda.catalog.dtos.ProductoUpdateRequest;
import java.util.List;

public interface ProductoService {

  List<ProductoResponse> getAll();

  List<ProductoResponse> getAllByCategoria(String categoria);

  ProductoResponse getById(Long id);

  ProductoResponse getByName(String name);

  void create(ProductoCreateRequest producto);

  void update(ProductoUpdateRequest producto);

  void deleteById(Long id);

}
