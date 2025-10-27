package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.ProductoVenta;
import com.example.demo.models.ProductoVentaId;

public interface ProductoVentaRepository extends JpaRepository<ProductoVenta, ProductoVentaId> {
}
