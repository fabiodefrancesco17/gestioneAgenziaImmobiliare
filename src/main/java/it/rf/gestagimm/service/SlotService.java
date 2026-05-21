package it.rf.gestagimm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.repository.SlotRepository;

@Service
public class SlotService {

	@Autowired
	private SlotRepository slotRepo;
	
	public List<Slot> listaSlot(){
		
		return slotRepo.findAll();
	}
	
	public Slot trovaSlot(Long idSlot) {
		
		return slotRepo.findById(idSlot).orElse(null);
	}
	
}
