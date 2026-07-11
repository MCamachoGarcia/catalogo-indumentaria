package com.fedemoda.catalog.models.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class Producto {

  private Long id = null;
  private String nombre;
  private String descripcion;
  private BigDecimal precio;
  private Categoria categoria;

  private final List<Imagen> imagenes = new ArrayList<>();
  private final List<VarianteProducto> variantes = new ArrayList<>();

  public Producto(String nombre, String descripcion, BigDecimal precio, Categoria categoria) {
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.precio = precio;
    this.categoria = categoria;
  }

  public void reemplazarImagenes(List<Imagen> imagenes) {
    this.imagenes.clear();
    this.imagenes.addAll(imagenes);
  }

  public void reemplazarVariantes(List<VarianteProducto> variantes) {
    this.variantes.clear();
    this.variantes.addAll(variantes);
  }

}
