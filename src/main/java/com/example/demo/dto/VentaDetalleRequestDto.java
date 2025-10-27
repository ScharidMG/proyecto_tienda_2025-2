package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class VentaDetalleRequestDto {
	
	private Integer idProducto;
	private Integer cantidad; 
	private double precio;


}
