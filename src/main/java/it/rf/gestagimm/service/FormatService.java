package it.rf.gestagimm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Format;
import it.rf.gestagimm.repository.FormatRepository;

@Service
public class FormatService {

	@Autowired
	private FormatRepository formRepo;
	
	public Format trovaFormat(Long idFormat) {
		
		return formRepo.findById(idFormat).orElse(null);
	}
}
