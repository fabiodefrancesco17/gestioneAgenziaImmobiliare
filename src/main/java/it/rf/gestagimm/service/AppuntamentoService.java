package it.rf.gestagimm.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.repository.AppuntamentoRepository;

@Service
public class AppuntamentoService {

	@Autowired
	private AppuntamentoRepository appRepo;
	
	public Appuntamento creaAppuntamentoVuoto() {
		
		Appuntamento app = new Appuntamento();
		
		return appRepo.save(app);
	}
	
	public List<Appuntamento> listaAppuntamenti(){
		return appRepo.findAll();
	}
	
	public List<Appuntamento> listaAppuntamentiOperatore(Long idOperatore, LocalDate dataAppuntamento){
		
		return appRepo.appuntamentiOperatore(idOperatore, dataAppuntamento);
	}
	
	public Appuntamento trovaAppuntamento(Long idAppuntamento) {
		
		return appRepo.findById(idAppuntamento).orElse(null);
	}
	
	public List<LocalTime> fasceDisponibiliPerOperatore(LocalDate dataAppuntamento, Long idOperatore){
		
		List<LocalTime> fasceDisponibili = new ArrayList<LocalTime>();
		
		LocalTime orarioMattina = LocalTime.of(9, 00);
		LocalTime inizioPausa = LocalTime.of(13, 00);
		LocalTime orarioPomeriggio = LocalTime.of(14, 00);
		LocalTime oraChiusura = LocalTime.of(18, 00);
		
		while(orarioMattina.isBefore(inizioPausa)) {
			fasceDisponibili.add(orarioMattina);
			orarioMattina = orarioMattina.plusMinutes(15);
		}
		
		while(orarioPomeriggio.isBefore(oraChiusura)) {
			fasceDisponibili.add(orarioPomeriggio);
			orarioPomeriggio = orarioPomeriggio.plusMinutes(15);
		}
		
		List<Appuntamento> listaAppuntamenti = appRepo.fasceOrarieOccupate(dataAppuntamento, idOperatore);
		
		for(int i=0; i<listaAppuntamenti.size(); i++) {
			
			LocalTime oraOccupata;
			LocalTime oraTemp = listaAppuntamenti.get(i).getOraInizioAppuntamento(); 
	
			while(!oraTemp.equals(listaAppuntamenti.get(i).getOraFineAppuntamento())) {
				
				oraOccupata = oraTemp;
				fasceDisponibili.remove(oraOccupata);
				
				oraTemp = (oraTemp.plusMinutes(15));
			}
		}
		
		for(int i=0; i<fasceDisponibili.size(); i++) {
			System.out.println(fasceDisponibili.get(i)); 
		}
				
		return fasceDisponibili;
	}
	
public List<LocalTime> fasceDisponibiliPerOperatoreOImmobile(LocalDate dataAppuntamento, Long idOperatore, Long idImmobile){
		
		List<LocalTime> fasceDisponibili = new ArrayList<LocalTime>();
		
		LocalTime orarioMattina = LocalTime.of(9, 00);
		LocalTime inizioPausa = LocalTime.of(13, 00);
		LocalTime orarioPomeriggio = LocalTime.of(14, 00);
		LocalTime oraChiusura = LocalTime.of(18, 00);
		
		while(orarioMattina.isBefore(inizioPausa)) {
			fasceDisponibili.add(orarioMattina);
			orarioMattina = orarioMattina.plusMinutes(15);
		}
		
		while(orarioPomeriggio.isBefore(oraChiusura)) {
			fasceDisponibili.add(orarioPomeriggio);
			orarioPomeriggio = orarioPomeriggio.plusMinutes(15);
		}
		//
		List<Appuntamento> listaAppuntamenti = appRepo.fasceOrarieOccupateConImmobileoOperatore(dataAppuntamento, idOperatore, idImmobile);
		
		for(int i=0; i<listaAppuntamenti.size(); i++) {
			
			LocalTime oraOccupata;
			LocalTime oraTemp = listaAppuntamenti.get(i).getOraInizioAppuntamento(); 
	
			while(!oraTemp.equals(listaAppuntamenti.get(i).getOraFineAppuntamento())) {
				
				oraOccupata = oraTemp;
				fasceDisponibili.remove(oraOccupata);
				
				oraTemp = (oraTemp.plusMinutes(15));
			}
		}
		
		for(int i=0; i<fasceDisponibili.size(); i++) {
			System.out.println(fasceDisponibili.get(i)); 
		}
				
		return fasceDisponibili;
	}
	
	public Appuntamento creaAppuntamento(LocalTime oraInizio, LocalDate dataAppuntamento, String note, Slot slot, Long idOperatore, StatoAppuntamento stato) {
		
		LocalTime oraFine = oraInizio.plusMinutes(slot.getDurataSlot());
		
		Boolean orarioMattina = (!oraInizio.isBefore(LocalTime.of(9, 0)) && !oraFine.isAfter(LocalTime.of(13, 0))); 
		Boolean orarioPomeriggio = (!oraInizio.isBefore(LocalTime.of(14, 0)) && !oraFine.isAfter(LocalTime.of(18, 0)));
		
		if(!orarioMattina && !orarioPomeriggio) {
			
			return null;
		}
		
		if(appRepo.appuntamentiOperatoreOccupatiPerDataEOra(dataAppuntamento, idOperatore, oraInizio, oraFine)==1) {
			
			return null;
		}
		
		Appuntamento appuntamento = new Appuntamento();
		
		appuntamento.setDataAppuntamento(dataAppuntamento);
		appuntamento.setNoteAppuntamento(note);
		appuntamento.setOraInizioAppuntamento(oraInizio);
		appuntamento.setOraFineAppuntamento(oraFine);
		appuntamento.setSlotAppuntamento(slot);
		appuntamento.setElencoStatiAppuntamento(stato);

		return appRepo.save(appuntamento);
	}
	
	public Appuntamento popolaAppuntamento(LocalTime oraInizio, LocalDate data,  String note, Slot slot, Appuntamento app, Long idOperatore, StatoAppuntamento stato) {
		
		LocalTime oraFine = oraInizio.plusMinutes(slot.getDurataSlot());
		
		Boolean orarioMattina = (!oraInizio.isBefore(LocalTime.of(9, 0)) && !oraFine.isAfter(LocalTime.of(13, 0))); 
		Boolean orarioPomeriggio = (!oraInizio.isBefore(LocalTime.of(14, 0)) && !oraFine.isAfter(LocalTime.of(18, 0)));
		
		if(!orarioMattina && !orarioPomeriggio) {
			
			return null;
		}
		
		if(appRepo.appuntamentiOperatoreOccupatiPerDataEOra(data, idOperatore, oraInizio, oraFine)==1) {
			
			return null;
		}
		
		app.setDataAppuntamento(data);
		app.setOraInizioAppuntamento(oraInizio);
		app.setOraFineAppuntamento(oraFine);
		app.setNoteAppuntamento(note);
		app.setSlotAppuntamento(slot);
		app.setElencoStatiAppuntamento(stato);
		
		return appRepo.save(app);	
	}
	
	public List<Appuntamento> listaAppuntamentiPerDataEOperatore(LocalDate data, Long idOperatore){
		
		return appRepo.appuntamentiOperatoreOccupatiPerData(data, idOperatore);
	}
	
	public List<Appuntamento> listaAppuntamentiPerDataOperatoreoImmobile(LocalDate data, Long idOperatore, Long idImmobile){
		
		return appRepo.appuntamentiPerDataOperatoreOImmobile(data, idOperatore, idImmobile);
	}
	
	public List<Appuntamento> listaAppuntamentiCliente(LocalDate data, Long idCliente){
		
		return appRepo.appuntamentiCliente(idCliente, data);
	}
	
	public Appuntamento cambiaStato(Appuntamento app, StatoAppuntamento stato) {
		
		app.setElencoStatiAppuntamento(stato);
		
		return this.appRepo.save(app);
	}
	
}
