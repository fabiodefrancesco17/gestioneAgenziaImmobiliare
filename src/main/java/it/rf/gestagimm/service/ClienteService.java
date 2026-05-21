package it.rf.gestagimm.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.hibernate.PropertyValueException;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.eccezioni.DuplicatiException;
import it.rf.gestagimm.eccezioni.NonTrovatoException;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.repository.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository clienteRepo;
	
	public List<Cliente> listaClienti(){
		
		List<Cliente> lista = clienteRepo.findAll();
		
		return lista;
	}
	
	public Cliente inserisciCliente(String cf, String cognome, String nome, String user, String password) {
		
		try {
		Cliente cliente = new Cliente();
		
		cliente.setCfCliente(cf);
		cliente.setCognomeCliente(cognome);
		cliente.setNomeCliente(nome);
		cliente.setUsernameCliente(user);
		cliente.setPasswordCliente(password);
		
		return clienteRepo.saveAndFlush(cliente);
		
		}catch(DataIntegrityViolationException e){
		
			throw new DataIntegrityViolationException("Cliente gia presente");
		}
	}
	
	public Cliente modificaCliente(String cfCliente, String nomeCliente, String cognomeCliente, String usernameCliente, String password) {
		
	
		Optional<Cliente> cliente = clienteRepo.findByCfCliente(cfCliente);
		
		if(cliente.isEmpty()) {
			
			throw new RuntimeException("cliente non trovato");
		}
		Cliente cli = cliente.get();
		
		cli.setNomeCliente(nomeCliente);
		cli.setCognomeCliente(cognomeCliente);
		cli.setUsernameCliente(usernameCliente);
		cli.setPasswordCliente(password);
		
		return clienteRepo.saveAndFlush(cli); 
	}
	
	public Cliente trovaClientePerCf2(String cf) {
		
		return this.clienteRepo.findByCfCliente(cf).orElseThrow(() -> new RuntimeException("cliente non trovato"));
	}
	
	public Cliente trovaCliente(Long idCliente) {
		
		return clienteRepo.findById(idCliente).orElse(null);
	}
	
	public Cliente trovaClientePerAppuntamento(Long idAppuntamento) {
		
		return clienteRepo.trovaClientePerAppuntamento(idAppuntamento);
	}
	
	public Optional<Cliente> loginCliente(String username, String password) {
		
		return clienteRepo.findByUsernameClienteAndPasswordCliente(username, password);
	}

	public Optional<Cliente> trovaClientePerCf(String cf){
		
		return this.clienteRepo.findByCfCliente(cf);
	}
	
	public Cliente salvaCliente(Cliente c) {
		
		return this.clienteRepo.save(c);
	}
	
	public Cliente modificaCliente(String nome, String cognome, Cliente c) {
		
		c.setNomeCliente(nome);
		c.setCognomeCliente(cognome);
		
		return this.clienteRepo.save(c);
	}
	
	public Boolean eliminaCliente(Cliente c) {
		
		this.clienteRepo.delete(c);
		return true;
	}
}
