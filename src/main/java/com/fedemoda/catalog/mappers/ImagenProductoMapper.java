package com.fedemoda.catalog.mappers;

import com.fedemoda.catalog.dtos.ImagenProductoRequest;
import com.fedemoda.catalog.dtos.ImagenProductoResponse;
import com.fedemoda.catalog.models.entities.Imagen;

public final class ImagenProductoMapper {

  private ImagenProductoMapper() {}

  public static ImagenProductoResponse toResponse(Imagen imagen) {
    if (imagen == null) {
      return null;
    }

    return new ImagenProductoResponse(
        imagen.getId(),
        imagen.getUrl(),
        imagen.getOrden()
    );
  }

  public static Imagen toEntity(ImagenProductoRequest request) {
    if (request == null) {
      return null;
    }

    return new Imagen(
        request.url(),
        request.orden()
    );
  }

}
