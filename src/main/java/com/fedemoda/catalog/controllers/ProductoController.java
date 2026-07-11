package com.fedemoda.catalog.controllers;

import com.fedemoda.catalog.dtos.ProductoCreateRequest;
import com.fedemoda.catalog.dtos.ProductoResponse;
import com.fedemoda.catalog.dtos.ProductoUpdateRequest;
import com.fedemoda.catalog.services.ProductoService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/catalogo/productos")
public class ProductoController {

  private final ProductoService productoService;

  public ProductoController(ProductoService productoService) {
    this.productoService = productoService;
  }

  @GetMapping
  public List<ProductoResponse> getAll() {
    return this.productoService.getAll();
  }

  @GetMapping("/{id}")
  public ProductoResponse getById(@PathVariable Long id) {
    return this.productoService.getById(id);
  }

  @GetMapping("/nombre/{nombre}")
  public ProductoResponse getByName(@PathVariable String nombre) {
    return this.productoService.getByName(nombre);
  }

  @GetMapping("/categoria/{categoria}")
  public List<ProductoResponse> getAllByCategoria(@PathVariable String categoria) {
    return this.productoService.getAllByCategoria(categoria);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public void create(ProductoCreateRequest producto) {
    this.productoService.create(producto);
  }

  @PatchMapping
  public void update(ProductoUpdateRequest producto) {
    this.productoService.update(producto);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteById(@PathVariable Long id) {
    this.productoService.deleteById(id);
  }

}
