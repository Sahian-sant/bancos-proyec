package com.mx.ApiRestBanco.dao;

import java.util.Date;
import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.ApiRestBanco.model.Clientes;

//LOS REPOSITORES QUE VIENEN DE SPRING DATA
//1--JPArEPOSITORY TIEN PAGINACION
//2--REPOSITORES


public interface ClientesDao extends JpaRepository<Clientes, Long> {
	

	public Clientes findByNumCliente(Integer numCliente);
	
	//agregar un metodo bajo el resorte (findBy)de los repositorios
	//Y despues 
	
    @Query(value = "SELECT * FROM CLIENTES_BANCO WHERE FECHA_NACIM = :FECHA_NACIM", nativeQuery = true)
    public List<Clientes> buscarXFechaNacim(@Param("FECHA_NACIM") Date fechaNacim);





	}