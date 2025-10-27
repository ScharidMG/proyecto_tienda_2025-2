package com.example.demo.services;

import com.example.demo.models.Producto;
import com.example.demo.models.Venta;
import com.example.demo.repositories.VentaRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VentaService {
	
	@Autowired
    private VentaRepository ventaRepository;

    public List<Venta> getAll() {
        return ventaRepository.findAll();
    }

    public Venta getVenta(Integer id) {
        return ventaRepository.findById(id).orElse(null);
    }

    public Venta save(Venta venta) {
        return ventaRepository.save(venta);
    }

    public Venta delete(Integer id) {
    	Venta venta = ventaRepository.findById(id).orElse(null);
        if (venta != null) {
        	ventaRepository.deleteById(id);
        }
        return venta;
    }
    
    public Venta updateVenta(Integer id, Venta ventaParam) {
        Venta ventaActual = ventaRepository.findById(id).orElse(null);
        if (ventaActual == null) {
            return null;
        }
        BeanUtils.copyProperties(ventaParam, ventaActual, "id");
        ventaRepository.save(ventaActual);
        return ventaActual;
    }
}
