package com.fedemoda.catalog.services.impl;

import com.fedemoda.catalog.dtos.ProductoCreateRequest;
import com.fedemoda.catalog.dtos.ProductoResponse;
import com.fedemoda.catalog.dtos.ProductoUpdateRequest;
import com.fedemoda.catalog.exceptions.BusinessException;
import com.fedemoda.catalog.exceptions.ResourceNotFoundException;
import com.fedemoda.catalog.mappers.ImagenProductoMapper;
import com.fedemoda.catalog.mappers.ProductoMapper;
import com.fedemoda.catalog.mappers.VarianteProductoMapper;
import com.fedemoda.catalog.models.entities.Categoria;
import com.fedemoda.catalog.models.entities.Imagen;
import com.fedemoda.catalog.models.entities.Producto;
import com.fedemoda.catalog.models.entities.VarianteProducto;
import com.fedemoda.catalog.repositories.CategoriaRepository;
import com.fedemoda.catalog.repositories.ProductoRepository;
import com.fedemoda.catalog.services.ProductoService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoServiceImpl implements ProductoService {

  private final ProductoRepository productoRepository;
  private final CategoriaRepository categoriaRepository;

  public ProductoServiceImpl(
      ProductoRepository productoRepository,
      CategoriaRepository categoriaRepository) {

    this.productoRepository = productoRepository;
    this.categoriaRepository = categoriaRepository;
  }

  @Override
  public List<ProductoResponse> getAll() {

    return productoRepository.findAll()
        .stream()
        .map(ProductoMapper::toResponse)
        .toList();
  }

  @Override
  public List<ProductoResponse> getAllByCategoria(String categoria) {

    Categoria categoriaBuscada = getCategoriaOrThrow(categoria);

    return productoRepository.findByCategoria(categoriaBuscada.getId())
        .stream()
        .map(ProductoMapper::toResponse)
        .toList();
  }

  @Override
  public ProductoResponse getById(Long id) {

    Producto producto = getProductoOrThrow(id);

    return ProductoMapper.toResponse(producto);
  }

  @Override
  public ProductoResponse getByName(String name) {

    Producto producto = productoRepository.findByName(name)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                "No existe un producto llamado " + name));

    return ProductoMapper.toResponse(producto);
  }

  @Override
  public void create(ProductoCreateRequest request) {

    validateCreateRequest(request);

    Categoria categoria = getCategoriaOrThrow(request.categoriaId());

    Producto producto = ProductoMapper.toEntity(request, categoria);

    productoRepository.save(producto);
  }

  @Override
  public void update(ProductoUpdateRequest request) {

    validateUpdateRequest(request);

    Producto producto = getProductoOrThrow(request.id());

    Categoria categoria = getCategoriaOrThrow(request.categoriaId());

    ProductoMapper.updateEntity(producto, request, categoria);

    productoRepository.save(producto);
  }

  @Override
  public void deleteById(Long id) {

    Producto producto = getProductoOrThrow(id);

    productoRepository.delete(producto);
  }

  private Producto getProductoOrThrow(Long id) {

    return productoRepository.findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                "No existe un producto con id " + id));
  }

  private Categoria getCategoriaOrThrow(Long id) {

    return categoriaRepository.findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                "No existe una categoría con id " + id));
  }

  private Categoria getCategoriaOrThrow(String nombre) {

    return categoriaRepository.findByNombre(nombre)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                "No existe la categoría " + nombre));
  }

  private void validateCreateRequest(ProductoCreateRequest request) {

    if (request == null)
      throw new BusinessException("El producto es obligatorio");

    validateCommonFields(
        request.nombre(),
        request.descripcion(),
        request.precio(),
        request.categoriaId());
  }

  private void validateUpdateRequest(ProductoUpdateRequest request) {

    if (request == null)
      throw new BusinessException("El producto es obligatorio");

    if (request.id() == null)
      throw new BusinessException("El id es obligatorio");

    validateCommonFields(
        request.nombre(),
        request.descripcion(),
        request.precio(),
        request.categoriaId());
  }

  private void validateCommonFields(
      String nombre,
      String descripcion,
      BigDecimal precio,
      Long categoriaId) {

    if (nombre == null || nombre.isBlank())
      throw new BusinessException("El nombre es obligatorio");

    if (descripcion == null || descripcion.isBlank())
      throw new BusinessException("La descripción es obligatoria");

    if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0)
      throw new BusinessException("El precio debe ser mayor a cero");

    if (categoriaId == null)
      throw new BusinessException("La categoría es obligatoria");
  }

}
