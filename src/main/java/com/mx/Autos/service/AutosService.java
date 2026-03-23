package com.mx.Autos.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Autos.dao.IAutosDAO;
import com.mx.Autos.domonio.Auto;
import com.mx.Autos.domonio.Dueno;
import com.mx.Autos.dto.AutoRequestDTO;
import com.mx.Autos.dto.AutoResponseDTO;



@Service
public class AutosService {

	@Autowired
	private IAutosDAO dao;	
	
	@Autowired
	private ModelMapper mapper;
	
	
	public List<AutoResponseDTO> listar() {
	    return dao.findAll().stream()
	            .map(p -> mapper.map(p, AutoResponseDTO.class))
	            .toList();
	}
	
	public AutoResponseDTO guardar(AutoRequestDTO dto) {
		Auto auto = mapper.map(dto, Auto.class);
		Auto guardado = dao.save(auto);
	    
	    return mapper.map(auto, AutoResponseDTO.class);
	    
	}
	
	public AutoResponseDTO buscar(int id) {
		Auto au = dao.findById(id).orElseThrow();
	    return mapper.map(au, AutoResponseDTO.class);
	}
	
	public AutoResponseDTO editar(int id, AutoRequestDTO dto) {

	   
	    Auto auto = dao.findById(id).orElseThrow();

	    
	    auto.setMarca(dto.getMarca());
	    auto.setModelo(dto.getModelo());
	    auto.setColor(dto.getColor());
	    auto.setPrecio(dto.getPrecio());

	  
	    auto.setDueno(mapper.map(dto.getDueno(), Dueno.class));

	    
	    Auto actualizado = dao.save(auto);

	   
	    return mapper.map(actualizado, AutoResponseDTO.class);
	}
	
	public void eliminar(int id) {
	    Auto auto = dao.findById(id).orElseThrow();
	    dao.delete(auto);
	}
	
	
	public List<AutoResponseDTO> buscarPorMarca(String marca) {
	    return dao.findByMarca(marca).stream()
	            .map(a -> mapper.map(a, AutoResponseDTO.class))
	            .toList();
	}
	
	public AutoResponseDTO buscarPorTelefono(String telefono) {
	    Auto au = dao.findByDuenoTelefono(telefono);
	    return mapper.map(au, AutoResponseDTO.class);
	}
	
	
}
