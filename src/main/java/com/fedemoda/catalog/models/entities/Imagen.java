package com.fedemoda.catalog.models.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Imagen {

  private Long id = null;
  private String url;
  private int orden;

  public Imagen(String url, int orden) {
    this.url = url;
    this.orden = orden;
  }

}