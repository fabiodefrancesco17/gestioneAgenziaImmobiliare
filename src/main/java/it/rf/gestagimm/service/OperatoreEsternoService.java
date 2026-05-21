package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.OperatoreEsterno;
import it.rf.gestagimm.repository.OperatoreEsternoRepository;

@Service
public class OperatoreEsternoService {

	@Autowired
	private OperatoreEsternoRepository opeEstRepo;
	
	public List<OperatoreEsterno> listaOperatoriEsterni(){
		
		return opeEstRepo.findAll();
	}
	
	public OperatoreEsterno inserisciOperatore(String cf, String cognome, String nome, Long cellulare) {
		
		try {
		OperatoreEsterno ope = new OperatoreEsterno();
		
		ope.setCfOperatoreEsterno(cf);
		ope.setNomeOperatoreEsterno(nome);
		ope.setCognomeOperatoreEsterno(cognome);
		ope.setCellulareOperatoreEsterno(cellulare);
		
		return opeEstRepo.saveAndFlush(ope);
		
		}catch(DataIntegrityViolationException e){
		
			throw new DataIntegrityViolationException("Operatore gia presente");
		}
	}
	
	public OperatoreEsterno modificaOperatore(String cf, String nome, String cognome, Long cellulare) {
		
	
		Optional<OperatoreEsterno> ope = opeEstRepo.findByCfOperatoreEsterno(cf);
		
		if(ope.isEmpty()) {
			
			throw new RuntimeException("operatore non trovato");
		}
		OperatoreEsterno operatore = ope.get();
		
		operatore.setCellulareOperatoreEsterno(cellulare);
		operatore.setNomeOperatoreEsterno(nome);
		operatore.setCognomeOperatoreEsterno(cognome);
		
		return opeEstRepo.saveAndFlush(operatore); 
	}
	
	public OperatoreEsterno trovaOperatoreEsterno(Long idOperatoreEsterno) {
		
		return opeEstRepo.findById(idOperatoreEsterno).orElse(null);
	}
	
}
