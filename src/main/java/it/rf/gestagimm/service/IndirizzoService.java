package it.rf.gestagimm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.repository.IndirizzoRepository;

@Service
public class IndirizzoService {

	@Autowired
	private IndirizzoRepository indRepo;
	
	public Indirizzo creaIndirizzo(String via, String regione, Integer civico, Integer cap, String comune, String provincia) {
		
		Indirizzo ind = new Indirizzo();
		
		ind.setVia(via);
		ind.setNomeRegione(regione);
		ind.setnCivico(civico);
		ind.setCap(cap);
		ind.setNomeComune(comune);
		ind.setNomeProvincia(provincia);
		
		return indRepo.save(ind);
		
	}
	
}
