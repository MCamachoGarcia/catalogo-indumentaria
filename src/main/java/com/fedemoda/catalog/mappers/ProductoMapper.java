package com.fedemoda.catalog.mappers;

import com.fedemoda.catalog.dtos.CategoriaProductoResponse;
import com.fedemoda.catalog.dtos.ImagenProductoRequest;
import com.fedemoda.catalog.dtos.ImagenProductoResponse;
import com.fedemoda.catalog.dtos.ProductoCreateRequest;
import com.fedemoda.catalog.dtos.ProductoResponse;
import com.fedemoda.catalog.dtos.ProductoUpdateRequest;
import com.fedemoda.catalog.dtos.VarianteProductoRequest;
import com.fedemoda.catalog.dtos.VarianteProductoResponse;
import com.fedemoda.catalog.models.entities.Categoria;
import com.fedemoda.catalog.models.entities.Imagen;
import com.fedemoda.catalog.models.entities.Producto;
import com.fedemoda.catalog.models.entities.VarianteProducto;
import java.util.List;

public final class ProductoMapper {

  private ProductoMapper() {
  }

  public static ProductoResponse toResponse(Producto producto) {
    if (producto == null) {
      return null;
    }

    CategoriaProductoResponse categoriaResponse =
        CategoriaProductoMapper.toResponse(producto.getCategoria());

    List<ImagenProductoResponse> imagenesResponse =
        producto.getImagenes()
            .stream()
            .map(ImagenProductoMapper::toResponse)
            .toList();

    List<VarianteProductoResponse> variantesResponse =
        producto.getVariantes()
            .stream()
            .map(VarianteProductoMapper::toResponse)
            .toList();

    return new ProductoResponse(
        producto.getId(),
        producto.getNombre(),
        producto.getDescripcion(),
        producto.getPrecio(),
        categoriaResponse,
        imagenesResponse,
        variantesResponse
    );
  }

  public static Producto toEntity(
      ProductoCreateRequest request,
      Categoria categoria) {

    if (request == null) {
      return null;
    }

    Producto producto = new Producto(
        request.nombre(),
        request.descripcion(),
        request.precio(),
        categoria
    );

    agregarImagenes(producto, request.imagenes());
    agregarVariantes(producto, request.variantes());

    return producto;
  }

  private static void agregarImagenes(Producto producto, List<ImagenProductoRequest> requests) {
    requests.stream()
        .map(ImagenProductoMapper::toEntity)
        .forEach(producto.getImagenes()::add);
  }

  private static void agregarVariantes(Producto producto, List<VarianteProductoRequest> requests) {
    requests.stream()
        .map(VarianteProductoMapper::toEntity)
        .forEach(producto.getVariantes()::add);
  }

  public static void updateEntity(
      Producto producto,
      ProductoUpdateRequest request,
      Categoria categoria) {

    if (producto == null || request == null) {
      return;
    }

    producto.setNombre(request.nombre());
    producto.setDescripcion(request.descripcion());
    producto.setPrecio(request.precio());
    producto.setCategoria(categoria);

    List<Imagen> imagenes = request.imagenes()
        .stream()
        .map(ImagenProductoMapper::toEntity)
        .toList();

    List<VarianteProducto> variantes = request.variantes()
        .stream()
        .map(VarianteProductoMapper::toEntity)
        .toList();

    producto.reemplazarImagenes(imagenes);
    producto.reemplazarVariantes(variantes);
  }

}
