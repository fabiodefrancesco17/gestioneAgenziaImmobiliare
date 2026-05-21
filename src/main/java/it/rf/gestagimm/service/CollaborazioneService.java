package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Collaborazione;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.OperatoreEsterno;
import it.rf.gestagimm.repository.CollaborazioneRepository;

@Service
public class CollaborazioneService {

	@Autowired
	private CollaborazioneRepository collRepo;
	
	public Collaborazione creaCollaborazione(OperatoreEsterno ope, Contratto cont, Double importo) {
		
		Collaborazione collaborazione = new Collaborazione();
		
		collaborazione.setContrattoCollaborazione(cont);
		collaborazione.setOpEsternoCollaborante(ope);
		collaborazione.setImportoCollaborazione(importo);
		
		return collRepo.save(collaborazione);
	}
	
	public List<Collaborazione> listaCollaborazioniContratto(Contratto c){
		
		return collRepo.findByContrattoCollaborazione(c);
	}
	
}
