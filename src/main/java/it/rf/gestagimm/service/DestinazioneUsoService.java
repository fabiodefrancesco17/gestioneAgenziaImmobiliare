package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.repository.DestinazioneUsoRepository;

@Service
public class DestinazioneUsoService {

	@Autowired
	private DestinazioneUsoRepository destRepo;
	
	public List<DestinazioneUso> listaDestinazioni(){
		
		return destRepo.findByIdDestinazioneUsoNot(3L);
	}
	
	public DestinazioneUso trovaDestinazione(Long idDestinazione) {
		
		return destRepo.findById(idDestinazione).orElse(null);
	}
}
