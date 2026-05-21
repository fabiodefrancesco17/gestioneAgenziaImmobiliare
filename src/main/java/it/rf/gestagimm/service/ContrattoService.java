package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.dto.ContrattoDTO;
import it.rf.gestagimm.dto.ContrattoOpeEstDTO;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.StatoContratto;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.repository.ContrattoRepository;

@Service
public class ContrattoService {

	@Autowired
	private ContrattoRepository contRepo;
	
	public Contratto creaContrattoVuoto(TipoContratto tipo, Immobile immobile) {
		
		Contratto contratto = new Contratto();
		
		contratto.setImmobileContratto(immobile);
		contratto.setTipoContrattoC(tipo);
		
		return contRepo.save(contratto);
	}
	
	public Contratto associaImmobile(Immobile imm, Long idContratto) {
		
		Contratto cont = contRepo.findById(idContratto).orElse(null);
		
		cont.setDataStipulaContratto(LocalDate.now());
		cont.setImmobileContratto(imm);
		
		return contRepo.save(cont);
	}
	
	public Contratto associaImmobileEsistente(Immobile imm, Long idContratto) {
		
		Contratto cont = contRepo.findById(idContratto).orElse(null);
		
		cont.setImmobileContratto(imm);
		
		return contRepo.save(cont);
		
	}
	
	public Contratto creaContratto(Immobile imm, TipoContratto tipo, LocalDate dataStipula, LocalDate dataFine, Double percentuale, StatoContratto stato) {
		
		Contratto cont = new Contratto();
		
		cont.setDataStipulaContratto(dataStipula);
		cont.setDataFineContratto(dataFine);
		cont.setImmobileContratto(imm);
		cont.setTipoContrattoC(tipo);
		cont.setPercentualeConcordataContratto(percentuale);
		cont.setImportoContratto(0.0);
		cont.setStatoContrattoContratto(stato);
		
		return contRepo.save(cont);
		
	}
	
	public Contratto creaContrattoSede(Immobile imm, TipoContratto tCon, LocalDate dataStipula, StatoContratto stato) {
		
		Contratto cont = new Contratto();
		
		cont.setImmobileContratto(imm);
		cont.setTipoContrattoC(tCon);
		cont.setDataStipulaContratto(dataStipula);
		cont.setDataFineContratto(dataStipula);
		cont.setImportoContratto(0.0);
		cont.setPercentualeConcordataContratto(0.0);
		cont.setStatoContrattoContratto(stato);
		
		return contRepo.save(cont);
		
	}
	
	public Contratto associaDettagliContratto(Double percentuale, LocalDate dataFine, Long idContratto) {
		
		Contratto cont = contRepo.findById(idContratto).orElse(null);
		
		cont.setDataFineContratto(dataFine);
		cont.setPercentualeConcordataContratto(percentuale);
		
		return contRepo.save(cont);
		
	}
	
	public List<ContrattoDTO> listaContrattiAttivi(Long idCliente, Long idOperatore){
		
		return contRepo.listaContrattiAttivi(LocalDate.now(), idCliente, idOperatore);
	}
	
	public Contratto trovaContratto(Long idContratto) {
		
		return contRepo.findById(idContratto).orElse(null);
	}

	public Contratto contrattoPerOfferta(Long idOfferta) {
		
		return contRepo.idContrattoPerOfferta(idOfferta);
	}
	
	public Contratto contrattoPerImmobileTipoContratto(Long idImmobile, Long idTipoContratto) {
		
		return this.contRepo.contrattoPerImmobileTipoContratto(idImmobile, idTipoContratto, LocalDate.now());
	}
	
	public List<ContrattoOpeEstDTO> listaContratti(Long idCliente){
		
		return contRepo.listaContrattiCount(idCliente);
	}
	
}
