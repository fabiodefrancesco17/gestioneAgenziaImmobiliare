package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Fattura;
import it.rf.gestagimm.repository.FatturaRepository;

@Service
public class FatturaService {

	@Autowired
	private FatturaRepository fatturaRepo;
	
	public List<Fattura> creaFattura(Double importo, Contratto contratto, Integer numeroFatture) {
		
		List<Fattura> fatture = new ArrayList<Fattura>();
		
		importo = importo * contratto.getPercentualeConcordataContratto() / 100;
		importo = importo/numeroFatture;			
		
		for(int i=0; i<numeroFatture; i++) {
			
			Fattura fattura = new Fattura();
			
			fattura.setContrattoFattura(contratto);
			fattura.setImportoFattura(importo);
			fattura.setSaldatoFattura(false);
			
			fatture.add(fatturaRepo.save(fattura));
		}
		return fatture;
	}
	
	public List<Fattura> listaFatture(){
		
		return fatturaRepo.findAll();
	}
	
	public Fattura trovaFattura(Long idFattura) {
		
		return fatturaRepo.findById(idFattura).orElse(null);
	}
	
	public Fattura saldaFattura(Fattura fattura) {
		
		fattura.setDataSaldoFattura(LocalDate.now());
		fattura.setSaldatoFattura(true);
		
		return fatturaRepo.save(fattura);
		
	}
	
}
