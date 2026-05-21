package it.rf.gestagimm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.repository.CategoriaOperatoreRepository;

@Service
public class CategoriaOperatoreService {

	@Autowired
	private CategoriaOperatoreRepository catOpRepo;

	public List<CategoriaOperatore> listaCategorie(){
		
		return catOpRepo.findAll();
	}
	
	public Optional<CategoriaOperatore> categoriaOperatore(Long idCategoria) {
		
		return catOpRepo.findById(idCategoria);
	}
	
}
