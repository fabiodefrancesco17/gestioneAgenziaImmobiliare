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
import it.rf.gestagimm.service.ClienteService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/clienti")
public class ClienteController {

	@Autowired
	private ClienteService cliServ;

	@GetMapping("/gestioneCliente")
	public String vaiGestioneCliente(Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaClienti", this.cliServ.listaClienti());

		return "gestioneCliente";
	}

	@PostMapping("/inserisciCliente")
	public String inserisciCliente(@RequestParam String nomeCliente,
											 String cognomeCliente, 
											 String cfCliente, 
											 String usernameCliente, 
											 String passwordCliente, 
											 RedirectAttributes rd){

		if(nomeCliente.isBlank() || cognomeCliente.isBlank() || cfCliente.isBlank() 
				|| usernameCliente.isBlank() || passwordCliente.isBlank()) {

			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/clienti/gestioneCliente";
		}

		try {
			this.cliServ.inserisciCliente(cfCliente, cognomeCliente, nomeCliente, usernameCliente, passwordCliente);	
			rd.addFlashAttribute("messaggio", "Inserimento effettuato correttamente");
			return "redirect:/clienti/gestioneCliente";

		}catch(Exception e){

			rd.addFlashAttribute("messaggio", e.getMessage());
			return "redirect:/clienti/gestioneCliente";
		}
	}

	@PostMapping("/modificaCliente")
	public String modificaCliente(@RequestParam Long idMod, 
											String nomeMod, 
											String cognomeMod, 
											String cfMod, 
											String userMod, 
											String passwordMod, 
											RedirectAttributes rd) {

		if(nomeMod.isBlank() || cognomeMod.isBlank() || cfMod.isBlank() || userMod.isBlank() || passwordMod.isBlank()) {
			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/clienti/gestioneCliente";
		}

		this.cliServ.modificaCliente(cfMod, nomeMod, cognomeMod, userMod, passwordMod);

		rd.addFlashAttribute("messaggio", "Modifica effettuata");
		return "redirect:/clienti/gestioneCliente";
	}
}