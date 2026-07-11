package com.fedemoda.catalog.models.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Categoria {

  private Long id = null;
  private String nombre;

  public Categoria(String nombre) {
    this.nombre = nombre;
  }

}
