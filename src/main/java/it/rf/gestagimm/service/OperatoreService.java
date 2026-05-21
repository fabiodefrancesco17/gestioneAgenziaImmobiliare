package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.OperatoreDTO;
import it.rf.gestagimm.eccezioni.DuplicatiException;
import it.rf.gestagimm.eccezioni.NonTrovatoException;
import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.OperatoreRepository;

@Service
public class OperatoreService {

	@Autowired
	private OperatoreRepository opeRepo;
		
	public Operatore loginOperatore(String user, String password) {
		
		Optional<Operatore> ope = opeRepo.findByUserOperatoreAndPasswordOperatore(user, password);
		
		if(ope.isEmpty()) {
			throw new NonTrovatoException("Operatore non trovato");
		}
		
		return ope.get();
	}
	
	public List<OperatoreDTO> listaOperatori(){
		
		return opeRepo.listaOperatori();
	}
	
	public Operatore inserisciOperatore(String nome, String cognome, String cf, String user, String password, CategoriaOperatore cat) {
	
		
		try {
		Operatore op = new Operatore();
		
		op.setNomeOperatore(nome);
		op.setCognomeOperatore(cognome);
		op.setCfOperatore(cf);
		op.setUserOperatore(user);
		op.setPasswordOperatore(password);
		op.setCategoriaOperatore(cat);

		return opeRepo.saveAndFlush(op); 
		
		}catch(DataIntegrityViolationException e){
			
			Throwable causa = e;
			
			while(causa != null) {
				
				if(causa instanceof ConstraintViolationException) {		
					throw new DuplicatiException("Operatore gia presente");
				}
				causa = causa.getCause(); 
			}
			throw new RuntimeException("Errore durante l'inserimento");
		}
	}
	
	public void modificaOperatore(String cf, String nome, String cognome, String username, String password, CategoriaOperatore cat) {
		
		
		Optional<Operatore> operatore = opeRepo.findByCfOperatore(cf);
		
		if(operatore.isEmpty()) {
			
			throw new NonTrovatoException("Cliente non presente");
		}
		Operatore ope = operatore.get();
		
		ope.setNomeOperatore(nome);
		ope.setCognomeOperatore(cognome);
		ope.setUserOperatore(username);
		ope.setPasswordOperatore(password);
		ope.setCategoriaOperatore(cat);
		
		opeRepo.saveAndFlush(ope);
	
	}
	
	public Operatore trovaOperatore(Long idOperatore) {
		
		return opeRepo.findById(idOperatore).orElse(null);
	}
}
