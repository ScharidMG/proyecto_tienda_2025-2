package com.example.demo.controllers;

import com.example.demo.models.Venta;
import com.example.demo.services.VentaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventas")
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
    public Venta postVenta(@RequestBody Venta venta) {
        return ventaService.save(venta);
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
