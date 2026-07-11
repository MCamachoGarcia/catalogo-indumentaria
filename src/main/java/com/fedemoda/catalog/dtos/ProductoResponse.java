package com.fedemoda.catalog.dtos;

import java.math.BigDecimal;
import java.util.List;

public record ProductoResponse(
    Long id,
    String nombre,
    String descripcion,
    BigDecimal precio,
    CategoriaProductoResponse categoria,
    List<ImagenProductoResponse> imagenes,
    List<VarianteProductoResponse> variantes
) {
}
