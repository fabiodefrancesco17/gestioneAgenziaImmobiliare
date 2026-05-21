package it.rf.gestagimm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.repository.StatoContrattoRepository;

@Service
public class StatoContrattoService {

	@Autowired
	private StatoContrattoRepository statoContRepo;
	
	public StatoContratto trovaStatoContratto(Long idStatoContratto) {
		
		return statoContRepo.findById(idStatoContratto).orElse(null);
	}
	
}
