package com.example.demo.controllers;

import com.example.demo.dto.VentaRequestDto;
import com.example.demo.models.Venta;
import com.example.demo.services.VentaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventas")
@CrossOrigin(origins = "*")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping()
    public List<Venta> getAllVentas() {
        return ventaService.getAll();
    }

    @GetMapping("/{id}")
    public Venta getVenta(@PathVariable("id") Integer id) {
        return ventaService.getVenta(id);
    }

    @PostMapping
	public String postVenta(@RequestBody VentaRequestDto ventaDto) {
		return ventaService.registrarVenta(ventaDto);
	}

    @PutMapping("/{id}")
    public Venta putVenta(@PathVariable("id") Integer id, @RequestBody Venta venta) {
        return ventaService.updateVenta(id, venta);
    }

    @DeleteMapping("/{id}")
    public Venta deleteVenta(@PathVariable("id") Integer id) {
        return ventaService.delete(id);
    }
}
