package com.example.demo.services;

import java.util.List;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Producto;
import com.example.demo.repositories.ProductoRepository;

@Service
public class ProductoService {
	
	@Autowired
    private ProductoRepository productoRepository;

    public List<Producto> getAll() {
        return productoRepository.findAll();
    }

    public Producto getProducto(Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto delete(Integer id) {
    	Producto producto = productoRepository.findById(id).orElse(null);
        if (producto != null) {
            productoRepository.deleteById(id);
        }
        return producto;
    }
    
    public Producto updateProducto(Integer id, Producto productoParam) {
        Producto productoActual = productoRepository.findById(id).orElse(null);
        if (productoActual == null) {
            return null;
        }
        BeanUtils.copyProperties(productoParam, productoActual, "id");
        productoRepository.save(productoActual);
        return productoActual;
    }

}
