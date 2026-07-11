package com.fedemoda.catalog.dtos;

public record VarianteProductoResponse(
    Long id,
    String color,
    String talle,
    Integer stock
) {
}
