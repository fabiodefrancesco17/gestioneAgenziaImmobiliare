package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.repository.PertinenzaRepository;

@Service
public class PertinenzaService {

	@Autowired
	private PertinenzaRepository pertRepo;
	
	public List<Pertinenza> listaPertinenze(){
		
		return pertRepo.findAll();
	}
	
	public Pertinenza cercaPertinenza(Long idPertinenza) {
		
		return pertRepo.findById(idPertinenza).orElse(null);
	}
	
}
