package it.rf.gestagimm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.AggiungiCollaborazioneDto;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.OperatoreEsterno;
import it.rf.gestagimm.service.ClienteService;
import it.rf.gestagimm.service.CollaborazioneService;
import it.rf.gestagimm.service.ContrattoService;
import it.rf.gestagimm.service.OperatoreEsternoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/contratti")
public class ContrattoController {

	@Autowired
	private ClienteService cliServ;
	
	@Autowired
	private OperatoreEsternoService opeEstServ;
	
	@Autowired
	private ContrattoService contServ;
	
	@Autowired
	private CollaborazioneService collServ;
	
	@GetMapping("/gestioneContratti")
	public String vaiGestioneContratti(HttpSession session, Model m) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");
		
		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}
		
		m.addAttribute("listaClienti", this.cliServ.listaClienti());
		
		return "gestioneContratti";
	}
	
	@PostMapping("/ricercaContratto")
	public String cercaContratto(@RequestParam(required = false) Long idCliente, RedirectAttributes rd) {
		
		if(idCliente == null) {
			rd.addFlashAttribute("messaggio", "Seleziona un cliente");
			return "redirect:/contratti/gestioneContratti";
		}
		
		rd.addFlashAttribute("listaContratti", this.contServ.listaContratti(idCliente));
		
		return "redirect:/contratti/gestioneContratti";
	}
	
	@GetMapping("/collaborazioniContratto")
	public String vaiOpeContratto(@RequestParam Long idContratto, Model m, HttpSession session) {
		
		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");
		
		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}
		
		Contratto c = this.contServ.trovaContratto(idContratto);
		
		session.setAttribute("idContratto", c.getIdContratto());
		
		m.addAttribute("listaOperatori", this.opeEstServ.listaOperatoriEsterni());
		m.addAttribute("listaCollaborazioni", this.collServ.listaCollaborazioniContratto(c));
		
		return "collaborazioniContratto";
	}
	
	@PostMapping("/aggiungiCollaborazione")
	public String aggiungiCollaborazione(@Valid AggiungiCollaborazioneDto dto,
										 BindingResult result,
										 HttpSession session,
										 RedirectAttributes rd) {
		
		Long idContratto = (Long) session.getAttribute("idContratto");
		
		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/contratti/collaborazioniContratto?idContratto=" + idContratto;
		}
		
		Contratto contratto = this.contServ.trovaContratto(idContratto);
		OperatoreEsterno ope = this.opeEstServ.trovaOperatoreEsterno(dto.getIdOperatoreEsterno());
		
		this.collServ.creaCollaborazione(ope, contratto, dto.getImporto());
		
		return "redirect:/contratti/collaborazioniContratto?idContratto=" + idContratto;
	}
}