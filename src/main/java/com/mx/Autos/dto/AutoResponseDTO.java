package com.mx.Autos.dto;

import lombok.Data;

@Data
public class AutoResponseDTO {
	
	private int id;
	private String marca;
	private String modelo;
	private String color;
	private double precio;
	private DuenoResponseDTO dueno;
	
	

}
