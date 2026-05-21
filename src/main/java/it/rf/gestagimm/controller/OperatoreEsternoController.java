package it.rf.gestagimm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.OperatoreEsternoService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/OperatoreEsterno")
public class OperatoreEsternoController {

	@Autowired
	private OperatoreEsternoService opeEstServ;

	@GetMapping("/gestioneOperatoreEsterno")
	public String vaiGestioneOperatoreEsterno(Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaOperatori", this.opeEstServ.listaOperatoriEsterni());

		return "gestioneOperatoreEsterno";
	}

	@PostMapping("/inserisciOperatoreEsterno")
	public String inserisciOperatoreEsterno(@RequestParam String nomeOpe,
											 String cognomeOpe, 
											 String cfOpe, 
											 Long cellulareOpe, 
											 RedirectAttributes rd){

		if(nomeOpe.isBlank() || cognomeOpe.isBlank() || cfOpe.isBlank() 
				|| cellulareOpe == null) {

			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/OperatoreEsterno/gestioneOperatoreEsterno";
		}

		try {
			this.opeEstServ.inserisciOperatore(cfOpe, cognomeOpe, nomeOpe, cellulareOpe);	
			rd.addFlashAttribute("messaggio", "Inserimento effettuato correttamente");
			return "redirect:/OperatoreEsterno/gestioneOperatoreEsterno";

		}catch(Exception e){

			rd.addFlashAttribute("messaggio", e.getMessage());
			return "redirect:/OperatoreEsterno/gestioneOperatoreEsterno";
		}
	}

	@PostMapping("/modificaOperatoreEsterno")
	public String modificaOperatoreEsterno(@RequestParam Long idMod, 
											String nomeMod, 
											String cognomeMod, 
											String cfMod, 
											Long cellMod, 
											RedirectAttributes rd) {

		if(nomeMod.isBlank() || cognomeMod.isBlank() || cfMod.isBlank() || cellMod == null) {
			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/OperatoreEsterno/gestioneOperatoreEsterno";
		}

		this.opeEstServ.modificaOperatore(cfMod, nomeMod, cognomeMod, cellMod);

		rd.addFlashAttribute("messaggio", "Modifica effettuata");
		return "redirect:/OperatoreEsterno/gestioneOperatoreEsterno";
	}
}