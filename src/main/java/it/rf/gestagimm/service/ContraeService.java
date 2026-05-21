package it.rf.gestagimm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contrae;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.repository.ContraeRepository;

@Service
public class ContraeService {

	 @Autowired
	 private ContraeRepository contRepo;
	 
	 public Contrae creaContrae(Cliente cli, Contratto cont) {
		 
		 Contrae contrae = new Contrae();
		 
		 contrae.setClienteContrae(cli);
		 contrae.setContrattoContrae(cont);
		 
		 return contRepo.save(contrae);
		 
	 }
}
