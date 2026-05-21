package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.StatoOfferta;
import it.rf.gestagimm.repository.OffertaRepository;

@Service
public class OffertaService {

	@Autowired
	private OffertaRepository offRepo;
	
	public Offerta creaOfferta(Double importo, Contratto contratto, StatoOfferta stato) {
		
		Offerta offerta = new Offerta();
		
		offerta.setContrattoOfferta(contratto);
		offerta.setDataOfferta(LocalDate.now());
		offerta.setImportoOfferta(importo);
		offerta.setStatoOffertaOfferta(stato);
		
		return offRepo.save(offerta);
		
	}
	
	public Offerta trovaOfferta(Long idOfferta) {
		
		return offRepo.findById(idOfferta).orElse(null);
	}
	
	public List<Offerta> listaOfferteContratto(Contratto contratto){
		
		return offRepo.findByContrattoOfferta(contratto);
	}
	
	public List<Offerta> listaOfferteImmobile(Long idImmobile){
		
		return offRepo.listaOfferteAppartamento(idImmobile);
	}
	
	public Offerta cambiaStatoOfferta(Offerta off, StatoOfferta stato) {
		
		off.setStatoOffertaOfferta(stato);
		
		return offRepo.save(off);
	}
}
