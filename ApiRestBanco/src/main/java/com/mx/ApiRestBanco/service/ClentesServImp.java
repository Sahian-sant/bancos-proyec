package com.mx.ApiRestBanco.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestBanco.dao.ClientesDao;
import com.mx.ApiRestBanco.model.Clientes;

//@Service para indicarle que vamos a realizar un servicio
@Service
public class ClentesServImp {
//inyeccion de dependencias
//@Autowired---me permite tener un mejor control de los objetos que se inicializan

	@Autowired
	ClientesDao clienteDao;
	
	//Esto quiere decir que no vas a realizar cambios en la base de datos
	@Transactional(readOnly=true)
	public List<Clientes>listar() {
		List<Clientes>registrosBd = clienteDao.findAll();
		
		return registrosBd ;
	}
	
	@Transactional
	public String guardar(Clientes cliente) {
		
	//Desarrollo de la logica
		//1--obtener los registros de la tabla
		//2--ciclo
		//3--condicional
		//4--Banderas
		
		String respuesta="guardado";
		boolean bandera=false;
		
		for(Clientes c:clienteDao.findAll()) {
			//los tipos de datos primitivosque no estan parseados se comparan con el ==
			//Los tipos de datos primitivos pero parseados con el .equals
			
			
			//los que no son tipo de datos primitivos con el .equal
			if(c.getNumCliente().equals(cliente.getNumCliente())) {
				respuesta="numClienteExiste";
				bandera=true;
				break;
			}else if (c.getNombre().equals(cliente.getNombre())&& c.getApp().equals(cliente.getApp())&& c.getApm().equals(cliente.getApm())){
				respuesta="Nombre Ya Existe";
				bandera=true;
				break;
			}
					
			
		}
		if(!bandera)
			clienteDao.save(cliente);
		return respuesta;
	}
	@Transactional(readOnly=true)
	public Clientes buscarXid(Long id) {
		Clientes clientEncon=clienteDao.findById(id).orElse(null);
		return clientEncon;
	}
	
	//validar :que el idExista,mandar mensaje
	@Transactional
	public boolean editar(Clientes cliente) {
		Clientes clienteEncon=clienteDao.findById(cliente.getIdCliente()).orElse(null);
		
		if (clienteEncon!=null) {
			clienteDao.save(cliente);
			return true;
		}else
          return false;
	}
	@Transactional
	public boolean eliminar(Long id) {
		Clientes clienteEnco=clienteDao.findById(id).orElse(null);
		if(clienteEnco != null) {
			clienteDao.deleteById(id);
			return true;
		}else
			return false;
	}
	@Transactional(readOnly = true)
	public Clientes BuscarxNum(Integer numCliente) {
	 return clienteDao.findByNumCliente(numCliente);
	}

	@Transactional(readOnly = true)
	public List<Clientes> buscarxFechaNaci(Date fechaNacim) {
		   return clienteDao.buscarXFechaNacim(fechaNacim);
	 
	}
	// Eliminar buscando por número de cliente
	
	public boolean eliminarNum(Integer numCliente) {
		Clientes clienteEnco=clienteDao.findByNumCliente(numCliente);
		if(clienteEnco != null) {
			 clienteDao.deleteById(clienteEnco.getIdCliente());
			return true;
		}else
			return false;
	}

	
	}
	
	
