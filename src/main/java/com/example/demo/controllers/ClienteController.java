package com.example.demo.controllers;

import com.example.demo.models.Cliente;
import com.example.demo.services.ClienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping()
    public List<Cliente> getAllClientes() {
        return clienteService.getAll();
    }

    @GetMapping("/{documento}")
    public Cliente getCliente(@PathVariable("documento") String documento) {
        return clienteService.getCliente(documento);
    }

    @PostMapping
    public Cliente postCliente(@RequestBody Cliente cliente) {
        return clienteService.save(cliente);
    }

    @PutMapping("/{documento}")
    public Cliente putCliente(@PathVariable("documento") String documento, @RequestBody Cliente cliente) {
        return clienteService.updateCliente(documento, cliente);
    }

    @DeleteMapping("/{documento}")
    public Cliente deleteCliente(@PathVariable("documento") String documento) {
        return clienteService.delete(documento);
    }
}
