package it.rf.gestagimm.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Format;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.repository.TipoContrattoRepository;

@Service
public class TipoContrattoService {

	@Autowired
	private TipoContrattoRepository tipoContRepo;
	
	public List<TipoContratto> listaTipiContratto(){
		
		return tipoContRepo.findAll();
	}
	
	public TipoContratto trovaTipoContratto(Long idTipo) {
		
		return tipoContRepo.findById(idTipo).orElse(null);
	}
	
	public List<TipoContratto> listaContrattiFormat(Format format){
	
		return tipoContRepo.findByFormatContratto(format);
	}
	
	public List<TipoContratto> listaContrattiAcquirente(Long idTipoContratto){
		
		return tipoContRepo.listaContrattiAcquirente(idTipoContratto);
	}
}
