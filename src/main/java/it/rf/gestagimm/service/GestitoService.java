package it.rf.gestagimm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Gestito;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.GestitoRepository;

@Service
public class GestitoService {

	@Autowired
	private GestitoRepository gestRepo;
	
	public Gestito creaGestito(Appuntamento app, Operatore ope, Contratto cont, Boolean pressoImmobile) {
		
		Gestito gest = new Gestito();
		
		gest.setContrattoGestito(cont);
		gest.setAppuntamentoGestito(app);
		gest.setOperatoreGestito(ope);
		gest.setPressoImmobileGestito(pressoImmobile);
		
		return gestRepo.save(gest);
		
	}
	
}
