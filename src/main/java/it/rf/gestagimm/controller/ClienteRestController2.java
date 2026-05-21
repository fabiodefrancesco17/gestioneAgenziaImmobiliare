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
@RequestMapping("/rest2")
public class ClienteRestController2 {

	@Autowired
	private ClienteService cliServ;
	
	@PostMapping("/creaCliente")
	public ResponseEntity<?> creaCliente(@RequestBody Cliente c){
		try {
			Cliente cliente = this.cliServ.inserisciCliente(c.getCfCliente(), c.getCognomeCliente(), c.getNomeCliente(), c.getUsernameCliente(), c.getPasswordCliente());
			return ResponseEntity.status(201).body(cliente);
		}catch(Exception e) {
			
			return ResponseEntity.status(409).body(e.getMessage());
		}
	}
	
	@GetMapping("/listaClienti")
	public ResponseEntity<?> listaClienti(){
		
		return ResponseEntity.status(200).body(this.cliServ.listaClienti());
	}
	
	@GetMapping("/cercaCliente/{cfCliente}")
	public ResponseEntity<?> cercaCliente(@PathVariable String cfCliente){
		
		try {
		Cliente cliente = this.cliServ.trovaClientePerCf2(cfCliente);
		return ResponseEntity.status(200).body(cliente);
		}catch(Exception e){
		
		return ResponseEntity.status(404).body(e.getMessage());
		}
	}
	
	@PutMapping("/modificaCliente/{cfCliente}")
	public ResponseEntity<?> modificaCliente(@PathVariable String cfCliente, @RequestBody Cliente c){
		
		try {
			Cliente cliente = this.cliServ.trovaClientePerCf2(cfCliente);
			return ResponseEntity.status(201).body(this.cliServ.modificaCliente(c.getNomeCliente(), c.getCognomeCliente(), cliente));
		}catch(Exception e){
		
			return ResponseEntity.status(404).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/eliminaCliente/{cfCliente}")
	public ResponseEntity<?> eliminaCliente(@PathVariable String cfCliente){
		
		try {
			Cliente cliente = this.cliServ.trovaClientePerCf2(cfCliente);
			this.cliServ.eliminaCliente(cliente);
			return ResponseEntity.status(200).body("cliente eliminato");
		}catch(Exception e) {
			return ResponseEntity.status(200).body(e.getMessage());
		}		
	}
}
