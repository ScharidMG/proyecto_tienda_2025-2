package com.example.demo.services;

import com.example.demo.models.Cliente;
import com.example.demo.repositories.ClienteRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> getAll() {
        return clienteRepository.findAll();
    }

    public Cliente getCliente(String documento) {
        return clienteRepository.findById(documento).orElse(null);
    }

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente delete(String documento) {
        Cliente cliente = clienteRepository.findById(documento).orElse(null);
        if (cliente != null) {
            clienteRepository.deleteById(documento);
        }
        return cliente;
    }

    public Cliente updateCliente(String documento, Cliente clienteParam) {
        Cliente clienteActual = clienteRepository.findById(documento).orElse(null);
        if (clienteActual == null) {
            return null;
        }
        BeanUtils.copyProperties(clienteParam, clienteActual, "documento");
        clienteRepository.save(clienteActual);
        return clienteActual;
    }
}
