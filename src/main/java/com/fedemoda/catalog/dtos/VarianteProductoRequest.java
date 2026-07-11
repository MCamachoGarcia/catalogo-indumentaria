package com.fedemoda.catalog.dtos;

public record VarianteProductoRequest(
    String color,
    String talle,
    Integer stock
) {
}
