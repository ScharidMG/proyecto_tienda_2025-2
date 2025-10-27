package com.example.demo.services;


import lombok.RequiredArgsConstructor;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Categoria;
import com.example.demo.repositories.CategoriaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
	
    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> getAll() {
        return categoriaRepository.findAll();
    }

    public Categoria getCategoria(Integer id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria delete(Integer id) {
    	Categoria categoria = categoriaRepository.findById(id).orElse(null);
        
        categoriaRepository.deleteById(id);
        
        return categoria;
    }
    
    public Categoria updateCategoria(Integer id, Categoria categoriaParam) {
        Categoria categoriaActual = categoriaRepository.findById(id).orElse(null);
       
        BeanUtils.copyProperties(categoriaParam, categoriaActual, "id");
        categoriaRepository.save(categoriaActual);
        return categoriaActual;
    }
}
