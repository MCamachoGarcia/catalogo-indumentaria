package com.fedemoda.catalog.models.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VarianteProducto {

  private Long id = null;
  private String color;
  private String talle;
  private int stock;

  public VarianteProducto(String color, String talle, int stock) {
    this.color = color;
    this.talle = talle;
    this.stock = stock;
  }

}