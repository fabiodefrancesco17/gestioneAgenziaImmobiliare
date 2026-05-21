package it.rf.gestagimm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.FatturaService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/fatture")
public class FatturaController {

	@Autowired
	private FatturaService fattServ;

	@GetMapping("/gestioneFatture")
	public String vaiGestioneFatture(HttpSession session, Model m) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaFatture", this.fattServ.listaFatture());

		return "gestioneFatture";
	}

	@PostMapping("/saldaFattura")
	public String saldaFattura(@RequestParam Long idFattura, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		this.fattServ.saldaFattura(this.fattServ.trovaFattura(idFattura));

		return "redirect:/fatture/gestioneFatture";
	}
}