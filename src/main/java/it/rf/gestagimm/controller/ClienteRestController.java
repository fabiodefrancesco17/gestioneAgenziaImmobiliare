package it.rf.gestagimm.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.service.ClienteService;

@RestController
@RequestMapping("/rest")
public class ClienteRestController {

	@Autowired
	private ClienteService cliServ;
	
	@PostMapping("/creaCliente")
	public ResponseEntity<?> creaCliente(@RequestBody Cliente c){
		
		Optional<Cliente> cliente = this.cliServ.trovaClientePerCf(c.getCfCliente());
		
		if(cliente.isPresent()) {
			return ResponseEntity.status(409).build();
		}
		
		Cliente cli = this.cliServ.salvaCliente(cliente.get());
		
		return ResponseEntity.status(201).body(cli);
	}
	
	@GetMapping("/listaClienti")
	public ResponseEntity<?> listaClienti(){
		
		return ResponseEntity.status(200).body(this.cliServ.listaClienti());
	}
	
	@GetMapping("/cercaCliente/{cfCliente}")
	public ResponseEntity<?> cercaCliente(@PathVariable String cfCliente){
		
		Optional<Cliente> cliente = this.cliServ.trovaClientePerCf(cfCliente);
		
		if(cliente.isPresent()) {
			
			return ResponseEntity.status(200).body(cliente.get());
		}
		
		return ResponseEntity.status(404).build();
	}
	
	@PutMapping("/modificaCliente/{cfCliente}")
	public ResponseEntity<?> modificaCliente(@PathVariable String cfCliente, @RequestBody Cliente c){
		
		Optional<Cliente> cliente = this.cliServ.trovaClientePerCf(cfCliente);
		
		if(cliente.isPresent()) {
			
			return ResponseEntity.status(201).body(this.cliServ.modificaCliente(c.getNomeCliente(), c.getCognomeCliente(), cliente.get()));
		}
		
		return ResponseEntity.status(404).build();
	}
	
	@DeleteMapping("/eliminaCliente/{cfCliente}")
	public ResponseEntity<?> eliminaCliente(@PathVariable String cfCliente){
		
		Optional<Cliente> cliente = this.cliServ.trovaClientePerCf(cfCliente);
		
		if(cliente.isPresent()) {
			
			this.cliServ.eliminaCliente(cliente.get());
			
			return ResponseEntity.status(200).build();
		}
		
		return ResponseEntity.status(404).build();
	}
	
}
