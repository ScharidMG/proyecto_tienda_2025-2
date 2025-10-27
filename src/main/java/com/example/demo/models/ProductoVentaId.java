package com.example.demo.models;


import lombok.*;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
@Data
public class ProductoVentaId implements Serializable {

    private Integer ventaId;
    private Integer productoId;
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductoVentaId)) return false;
        ProductoVentaId that = (ProductoVentaId) o;
        return Objects.equals(productoId, that.productoId) && Objects.equals(ventaId, that.ventaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productoId, ventaId);
    }
}

