package it.rf.gestagimm.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.CategoriaOperatore;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.CategoriaOperatoreService;
import it.rf.gestagimm.service.OperatoreService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/operatori")
public class OperatoreController {

	@Autowired
	private CategoriaOperatoreService catOpService;

	@Autowired
	private OperatoreService opeServ;

	@GetMapping("/gestioneOperatore")
	public String vaiGestioneOperatore(Model m, HttpSession session){

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaCategorie", this.catOpService.listaCategorie());
		m.addAttribute("listaOperatori", this.opeServ.listaOperatori());

		return "gestioneOperatore";
	}

	@PostMapping("/inserisciOperatore")
	public String inserisciOperatore(@RequestParam String nomeOperatore,
											   String cognomeOperatore, 
											   String cfOperatore, 
											   String usernameOperatore, 
											   String passwordOperatore, 
											   Long idCategoria, 
											   RedirectAttributes rd) {

		if(nomeOperatore.isBlank() || cognomeOperatore.isBlank() || cfOperatore.isBlank() 
				|| usernameOperatore.isBlank() || passwordOperatore.isBlank()) {

			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/operatori/gestioneOperatore";
		}

		Optional<CategoriaOperatore> cat = this.catOpService.categoriaOperatore(idCategoria);

		try {
			this.opeServ.inserisciOperatore(nomeOperatore,
										cognomeOperatore, 
										cfOperatore, 
										usernameOperatore, 
										passwordOperatore, 
										cat.get());

			rd.addFlashAttribute("messaggio", "Inserimento effettuato correttamente");
			return "redirect:/operatori/gestioneOperatore";

		}catch(Exception e){

			rd.addFlashAttribute("messaggio", e.getMessage());
			return "redirect:/operatori/gestioneOperatore";
		}
	}

	@PostMapping("/modificaOperatore")
	public String modificaOperatore(@RequestParam Long idMod,
											  String nomeMod, 
											  String cognomeMod, 
											  String cfMod, 
											  String userMod, 
											  String passwordMod, 
											  Long idCatMod, 
											  RedirectAttributes rd) {

		if(nomeMod.isBlank() || cognomeMod.isBlank() || cfMod.isBlank() || userMod.isBlank() || passwordMod.isBlank()) {
			rd.addFlashAttribute("messaggio", "Inserisci tutti i campi");
			return "redirect:/operatori/gestioneOperatore";
		}

		Optional<CategoriaOperatore> cat = this.catOpService.categoriaOperatore(idCatMod);

		this.opeServ.modificaOperatore(cfMod, nomeMod, cognomeMod, userMod, passwordMod, cat.get());

		rd.addFlashAttribute("messaggio", "Modifica effettuata");
		return "redirect:/operatori/gestioneOperatore";
	}
}