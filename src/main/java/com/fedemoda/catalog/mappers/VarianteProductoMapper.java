package com.fedemoda.catalog.mappers;

import com.fedemoda.catalog.dtos.VarianteProductoRequest;
import com.fedemoda.catalog.dtos.VarianteProductoResponse;
import com.fedemoda.catalog.models.entities.VarianteProducto;

public final class VarianteProductoMapper {

  private VarianteProductoMapper() {}

  public static VarianteProductoResponse toResponse(VarianteProducto variante) {
    if (variante == null) {
      return null;
    }

    return new VarianteProductoResponse(
        variante.getId(),
        variante.getColor(),
        variante.getTalle(),
        variante.getStock()
    );
  }

  public static VarianteProducto toEntity(VarianteProductoRequest request) {
    if (request == null) {
      return null;
    }

    return new VarianteProducto(
        request.color(),
        request.talle(),
        request.stock()
    );
  }

}
