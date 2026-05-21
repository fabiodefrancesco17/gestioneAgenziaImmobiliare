package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.repository.StatoOffertaRepository;

@Service
public class StatoOffertaService {

	@Autowired
	private StatoOffertaRepository statoOffrepo;
	
	public List<StatoOfferta> listaStatiOfferta(){
		
		return statoOffrepo.findByIdStatoOffertaNot(2L);
	}
	
	public StatoOfferta trovaStatoOfferta(Long idStatoOfferta) {
		
		return statoOffrepo.findById(idStatoOfferta).orElse(null);
	}
	
}
