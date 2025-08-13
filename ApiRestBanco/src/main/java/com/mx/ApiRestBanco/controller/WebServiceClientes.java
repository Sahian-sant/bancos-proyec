package com.mx.ApiRestBanco.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestBanco.model.Clientes;
import com.mx.ApiRestBanco.service.ClentesServImp;

@RestController
@RequestMapping(path ="WebServiceClientes")
@CrossOrigin(origins = "*")

public class WebServiceClientes {

	//@RestController  --nos permite marcar como controlador de solicitudes y se
	//utiliza para crear servicios resFull--ApiRest o web services de tipo res
	//--JSON-- es un formato de texto plano
	
	
	//@RequestMapping --se utiliza para formar nuestros recursos o url
	
	
	
	//@CrossOrigin---es por seguridad para nuestra aplicacion no se bloquea pr el navegador
	//inyeccion de dependencia
	
	@Autowired
	ClentesServImp clientesServImp;
	//PETICIONES:GET,POST,PUT,VIEW
	
	//FORMAR URL --necesitamos formarla porque estamos ocupando
	//el protocolo http
	//URL ---urlServidorLocal/pathClase/pathMetodo
	
	//http://localhost:9000/WebServiceClientes/mostrar
	@GetMapping(path = "mostrar")
	public List<Clientes> mostrar() {
	    return clientesServImp.listar();
	}

	// http://localhost:9000/WebServiceClientes/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Clientes cliente)   {
	    try {
	        String response = clientesServImp.guardar(cliente);

	        if (response.equals("numClienteExiste"))
	            return new ResponseEntity<>("Ese número de cliente ya existe",HttpStatus.OK);
	        else if (response.equals("nombreYaExiste"))
	            return new ResponseEntity<>("Ese nombre de cliente ya existe",HttpStatus.OK);
	        else
	            return new ResponseEntity<>(cliente,HttpStatus.CREATED);

	    } catch (Exception e) {
	        // TODO: handle exception
	        return new ResponseEntity<>("Error al guardar", HttpStatus.OK);
	    }
	}
	//http:localhost:9000/WebServiceClientes/buscarXid
	@PostMapping(path = "buscarXid")
	public Clientes buscarXid(@RequestBody Clientes cliente) {
		return clientesServImp.buscarXid(cliente.getIdCliente());
		
	}
	//http://localhost:9000/WebServiceClientes/editar
	@PutMapping(path="editar")
	public ResponseEntity<?>editar(@RequestBody Clientes cliente){
	boolean Response=clientesServImp.editar(cliente);
	if(Response==true)
		return new ResponseEntity<>(cliente,HttpStatus.CREATED);
	else
		return new ResponseEntity <>("no se edito ese registro no existe",HttpStatus.OK);
	}
	
	@PostMapping(path="eliminar")
	public ResponseEntity<String>eliminar(@RequestBody Clientes cliente){
		boolean response=clientesServImp.eliminar(cliente.getIdCliente());
		if (response==true)
			return new ResponseEntity<>("Eliminado correctamente",HttpStatus.OK);
		else
			return new ResponseEntity<>("No se elimino,ese registro,ese registro no existe",HttpStatus.OK);
		
	}
	
	//PARA DESARROLLAR LAS FUNCIONALIDADES QUE LES SOLICITAN:
	//1..OCUPAR LOS METODOS DE LOS REPOSITORIOS
	//2.-DESARROLLO DE NOSOTROS LA LOGICA
	//3..AGREANDO METODOS BAJO EL RESORTE DE LOS REPOSITORIOS
	//4..PODEMOS AGREGAR QUERYS
	
	
	
	
	
	// Petición para buscar por número de cliente
	@GetMapping(path = "BuscarxNum/{numCliente}")
	public Clientes BuscarxNumb(@PathVariable("numCliente") Integer numCliente) {
	    return clientesServImp.BuscarxNum(numCliente);
	}
	// Petición para buscar por fecha de nacimiento

    @PostMapping(path = "buscarXfecha")
    public List<Clientes> buscarXfechaNaci(@RequestBody Clientes cliente) {
        return clientesServImp.buscarxFechaNaci(cliente.getFechaNacim());
    }
		//Eliminar buscando por numero cliente
	
    @DeleteMapping(path = "EliminarxNum/{numCliente}")
    public ResponseEntity<String> EliminarxNum (@PathVariable("numCliente") Integer numCliente) {
	    boolean eliminado = clientesServImp.eliminarNum(numCliente);
	    if (eliminado) {
	        return new ResponseEntity<>("Eliminado correctamente", HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>("No se pudo eliminar, ese número de cliente no se encuentra", HttpStatus.OK);
	    }
	}
	 
	}
