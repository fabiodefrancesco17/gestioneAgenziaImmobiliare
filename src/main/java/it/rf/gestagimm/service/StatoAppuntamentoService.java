package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.repository.StatoAppuntamentoRepository;

@Service
public class StatoAppuntamentoService {

	@Autowired
	private StatoAppuntamentoRepository statoRepo;
	
	public StatoAppuntamento trovaStato(Long idStato) {
		
		return this.statoRepo.findById(idStato).orElse(null);
	}
	
	public List<StatoAppuntamento> listaStatiAppuntamento(){
		
		return this.statoRepo.findByIdStatoAppuntamentoNot(2L);
	}
	
}
