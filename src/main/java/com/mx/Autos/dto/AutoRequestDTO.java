package com.mx.Autos.dto;

import lombok.Data;

@Data
public class AutoRequestDTO {

	private String marca;
	private String modelo;
	private String color;
	private double precio;
	private DuenoRequestDTO dueno;
	
	
	
}
