package com.example.demo.services;

import com.example.demo.dto.VentaDetalleRequestDto;
import com.example.demo.dto.VentaRequestDto;
import com.example.demo.models.Cliente;
import com.example.demo.models.ProductoVenta;
import com.example.demo.models.ProductoVentaId;
import com.example.demo.models.Producto;
import com.example.demo.models.Venta;
import com.example.demo.repositories.ClienteRepository;
import com.example.demo.repositories.ProductoRepository;
import com.example.demo.repositories.VentaRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService {
	
	@Autowired
    private VentaRepository ventaRepository;
	
	@Autowired
	ClienteRepository clienteRepository;

	@Autowired
	ProductoRepository productoRepository;

    public List<Venta> getAll() {
        return ventaRepository.findAll();
    }

    public Venta getVenta(Integer id) {
        return ventaRepository.findById(id).orElse(null);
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
    
    
    public String registrarVenta(VentaRequestDto venta) {
		
		String documento = venta.getDocumento();
		if (!clienteRepository.existsById(documento)) {
            throw new RuntimeException("Cliente not found with documento: " + documento);
        }
		
		Cliente cliente = clienteRepository.findById(documento).orElse(null);
		
		List<VentaDetalleRequestDto> detalles = venta.getDetalle();
		
		Venta ventaNew = new Venta();
		ventaNew.setCliente(cliente);
		ventaNew.setFecha(LocalDate.now());	
		ventaNew.setProductos(new ArrayList<ProductoVenta>());
		
		Venta ventaCreada = ventaRepository.save(ventaNew);
		
		Double totalVenta = 0D;
		
		for(VentaDetalleRequestDto detalle: detalles) {
			
			Integer idProducto = detalle.getIdProducto();
			
			if (!productoRepository.existsById(idProducto)) {
	            throw new RuntimeException("Producto not found: " + idProducto);
	        }
			
			Producto producto = productoRepository.findById(idProducto).orElse(null);
			
			if(producto.getCantidad() < detalle.getCantidad()) {
				throw new RuntimeException("No ha suficientes existencias del producto: " + idProducto);
			}
			
			ProductoVenta productoVenta = new ProductoVenta();
			productoVenta.setProducto(producto);
			productoVenta.setVenta(ventaNew);
			productoVenta.setCantidad(detalle.getCantidad());
			productoVenta.setPrecio(detalle.getPrecio());
			
			ProductoVentaId productoVentaId = new ProductoVentaId();
			productoVentaId.setProductoId(idProducto);
			productoVentaId.setVentaId(ventaCreada.getId());
			productoVenta.setId(productoVentaId);
			
			totalVenta += detalle.getCantidad() * detalle.getPrecio();
			ventaNew.getProductos().add(productoVenta);
		}
		
		ventaCreada.setTotal(totalVenta);
		ventaRepository.save(ventaCreada);
		
		return "Venta finalizada";
	} 
}
