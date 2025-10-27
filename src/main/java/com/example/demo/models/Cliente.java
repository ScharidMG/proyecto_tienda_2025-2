package com.example.demo.models;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
public class Cliente {

    @Id
    private String documento;

    @Column(nullable = false)
    private String nombre;

    @Column(name="fecha_nacimiento")
	private Date fechaNacimiento;

    private String email;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Venta> ventas;
}
