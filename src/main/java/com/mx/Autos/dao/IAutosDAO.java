package com.mx.Autos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Autos.domonio.Auto;

public interface IAutosDAO extends JpaRepository<Auto, Integer> {
	
	List<Auto> findByMarca(String marca);

	Auto findByDuenoTelefono(String telefono);
	
}
