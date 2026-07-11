package com.fedemoda.catalog.mappers;

import com.fedemoda.catalog.dtos.CategoriaProductoResponse;
import com.fedemoda.catalog.models.entities.Categoria;

public final class CategoriaProductoMapper {

  private CategoriaProductoMapper() {}

  public static CategoriaProductoResponse toResponse(Categoria categoria) {
    if (categoria == null) {
      return null;
    }

    return new CategoriaProductoResponse(
        categoria.getId(),
        categoria.getNombre()
    );
  }

}
