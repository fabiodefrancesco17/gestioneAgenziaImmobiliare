package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.ImmobileConContrattoDTO;
import it.rf.gestagimm.dto.ImmobileConOfferteDTO;
import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.repository.ImmobileRepository;

@Service
public class ImmobileService {

	@Autowired
	private ImmobileRepository immRepo;
	
	public Immobile creaImmobile(String descrizione, Integer foglio, Integer particella, Integer subalterno, Integer nBagni, Integer nVani, Double mq, Integer piano, DestinazioneUso dest, Double valore, Indirizzo indirizzo) {
		
		Immobile imm = new Immobile();
		
		imm.setDescrizioneImmobile(descrizione);
		imm.setFoglioImmobile(foglio);
		imm.setParticellaImmobile(particella);
		imm.setSubalternoImmobile(subalterno);
		imm.setnBagniImmobile(nBagni);
		imm.setnVaniImmobile(nVani);
		imm.setMqImmobile(mq);
		imm.setPianoImmobile(piano);
		imm.setOccupato(false);
		imm.setDestinazioneUsoImmobile(dest);
		imm.setValImmobile(valore);
		imm.setIndirizzoImmobile(indirizzo);
		
		return immRepo.save(imm);
	}
	
	public Immobile trovaImmobilePerAppuntamento(Long idAppuntamento) {
		
		return immRepo.cercaImmobilePerIdAppuntamento(idAppuntamento);
	}
	
	public Immobile trovaImmobile(Long idImmobile) {
		
		return immRepo.findById(idImmobile).orElse(null);
	}
	
	public List<Immobile> listaImmobiliDisponibili(){
		
		return immRepo.findByOccupato(false);
	}
	
	public List<ImmobileConOfferteDTO> listaImmobiliConNOfferte(Long idCliente){
		
		return immRepo.immobileConNOfferte(idCliente);
	}
	
	public Immobile cercaImmobilePerOfferta(Long idOfferta) {
		
		return immRepo.cercaImmobilePerOfferta(idOfferta);
	}
	
	public Immobile cambiaStatoImmobile(Immobile immobile) {
		
		immobile.setOccupato(true);
		
		return immRepo.save(immobile);
	}
	
	public List<ImmobileConContrattoDTO> trovaImmobiliConContrattoDisponibili(){
		
		return immRepo.trovaImmobiliConContrattoDisponibili();
	}
	
}
