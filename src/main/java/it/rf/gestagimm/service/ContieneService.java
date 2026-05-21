package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.ContieneDTO;
import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.repository.ContieneRepository;

@Service
public class ContieneService {

	@Autowired
	private ContieneRepository contRepo;
	
	public Contiene creaContiene(String descrizione, Double mq, Boolean esterno, Boolean legittimo, Immobile imm, Pertinenza p) {
		
		Contiene contiene = new Contiene();
		
		contiene.setDescrizioneContiene(descrizione);
		contiene.setEsternoContiene(esterno);
		contiene.setImmobileContiene(imm);
		contiene.setLegittimoContiene(legittimo);
		contiene.setMqContiene(mq);
		contiene.setPertinenzaContiene(p);
		
		return contRepo.save(contiene);
		
	}
	
	public List<ContieneDTO> pertinenzeAppartamento(Long idImmobile){
		
		return contRepo.elencoPertinenzeImmobile(idImmobile);
	}
	
	public List<Contiene> trovaContienePerAppuntamento(Long idAppuntamento){
		
		return contRepo.elencoPertinenzeImmobilePerIdAppuntamento(idAppuntamento);
	}
	
}
