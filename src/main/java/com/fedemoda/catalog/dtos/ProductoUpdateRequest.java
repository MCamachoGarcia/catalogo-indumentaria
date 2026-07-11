package com.fedemoda.catalog.dtos;

import java.math.BigDecimal;
import java.util.List;

public record ProductoUpdateRequest(
    Long id,
    String nombre,
    String descripcion,
    BigDecimal precio,
    Long categoriaId,
    List<ImagenProductoRequest> imagenes,
    List<VarianteProductoRequest> variantes
) {
}
