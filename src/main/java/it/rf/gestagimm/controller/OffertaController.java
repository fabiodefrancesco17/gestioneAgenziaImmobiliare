package it.rf.gestagimm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.ContieneDTO;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Offerta;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.service.ClienteService;
import it.rf.gestagimm.service.ContieneService;
import it.rf.gestagimm.service.ContrattoService;
import it.rf.gestagimm.service.FatturaService;
import it.rf.gestagimm.service.ImmobileService;
import it.rf.gestagimm.service.OffertaService;
import it.rf.gestagimm.service.StatoOffertaService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/offerte")
public class OffertaController {

	@Autowired
	private ClienteService cliServ;

	@Autowired
	private ContrattoService contServ;

	@Autowired
	private ContieneService contieneServ;

	@Autowired
	private ImmobileService immServ;

	@Autowired
	private OffertaService offServ;

	@Autowired
	private StatoOffertaService statoOffServ;

	@Autowired
	private FatturaService fattServ;

	@GetMapping("/gestioneOfferte")
	public String vaiGestioneOfferte(Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaClienti", this.cliServ.listaClienti());

		return "gestioneOfferte";
	}

	@PostMapping("/ricercaContrattiCliente")
	public String ricercaContratti(@RequestParam(required = false) Long idCliente, Model m, RedirectAttributes rd, HttpSession session) {

		if(idCliente == null) {
			rd.addFlashAttribute("messaggio", "inserisci un cliente");
			return "redirect:/offerte/gestioneOfferte";
		}
		
		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");
		
		m.addAttribute("listaClienti", this.cliServ.listaClienti());
		m.addAttribute("listaContratti", this.contServ.listaContrattiAttivi(idCliente, ope.getIdOperatore()));
		m.addAttribute("listaImmobili", this.immServ.listaImmobiliConNOfferte(idCliente));

		return "gestioneOfferte";
	}

	@GetMapping("/faiOfferta")
	public String vaiFaiOfferta(@RequestParam Long idContratto, Long idImmobile, Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Contratto contratto = this.contServ.trovaContratto(idContratto);
		Immobile immobile = this.immServ.trovaImmobile(idImmobile);
		List<ContieneDTO> contiene = this.contieneServ.pertinenzeAppartamento(idImmobile);

		session.setAttribute("contratto", contratto);
		m.addAttribute("listaContiene", contiene);
		session.setAttribute("immobile", immobile);

		return "faiOfferta";
	}

	@PostMapping("/faiOfferta")
	public String faiOfferta(@RequestParam(required = false) Double importoOfferta, HttpSession session, RedirectAttributes rd) {

		Contratto contratto = (Contratto) session.getAttribute("contratto");
		Immobile immobile = (Immobile) session.getAttribute("immobile");
		
		if(importoOfferta == null) {
			rd.addFlashAttribute("messaggio", "Inserisci un importo");
			return "redirect:/offerte/faiOfferta?idImmobile=" + immobile.getIdImmobile() +  "&idContratto=" + contratto.getIdContratto();
		}
		
		this.offServ.creaOfferta(importoOfferta, contratto, this.statoOffServ.trovaStatoOfferta(2L));

		return "redirect:/offerte/gestioneOfferte";
	}

	@GetMapping("/visualizzaOffertaContratto")
	public String vaiVisualizzaOfferta(@RequestParam Long idContratto, Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Contratto contratto = this.contServ.trovaContratto(idContratto);

		m.addAttribute("listaOfferte", this.offServ.listaOfferteContratto(contratto));

		return "VisualizzaOffertaContratto";
	}

	@GetMapping("/visualizzaOfferteImmobile")
	public String vaiVisualizzaOfferteImmobile(@RequestParam Long idImmobile, Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		session.setAttribute("idImmobile", idImmobile);
		
		m.addAttribute("listaOfferte", this.offServ.listaOfferteImmobile(idImmobile));
		m.addAttribute("listaStati", this.statoOffServ.listaStatiOfferta());

		return "visualizzaOfferteImmobile";
	}

	@PostMapping("/accettaOfferta")
	public String accettaOfferta(@RequestParam Long idOfferta,
								 @RequestParam(required = false) Long idStatoOfferta,
								 @RequestParam(required = false) Integer nFattureProprietario,
								 @RequestParam(required = false) Integer nFattureCliente,
								 RedirectAttributes rd,
								 HttpSession session) {

		Long idImmobile = (Long) session.getAttribute("idImmobile");
		
		if(idStatoOfferta == null) {
			rd.addFlashAttribute("messaggio", "Decidi se accettare o rifiutare l'offerta");
			return "redirect:/offerte/visualizzaOfferteImmobile?idImmobile=" + idImmobile;
		}
		
		if(nFattureProprietario == null || nFattureCliente == null) {
			rd.addFlashAttribute("messaggio", "Inserisci il numero di fatture desiderate per entrambi i clienti");
			return "redirect:/offerte/visualizzaOfferteImmobile?idImmobile=" + idImmobile;
		}
		
		Offerta offerta = this.offServ.cambiaStatoOfferta(this.offServ.trovaOfferta(idOfferta), this.statoOffServ.trovaStatoOfferta(idStatoOfferta));

		if(idStatoOfferta == 1) {
			Immobile immobile = this.immServ.cercaImmobilePerOfferta(offerta.getIdOfferta());
			this.immServ.cambiaStatoImmobile(immobile);

			Contratto contTemp = this.contServ.contrattoPerOfferta(idOfferta);

			Long idTipoContratto = contTemp.getTipoContrattoC().getIdTipoContratto() + 1;

			Contratto contrattoProprietario = this.contServ.contrattoPerImmobileTipoContratto(immobile.getIdImmobile(), idTipoContratto);
			Contratto contrattoAcquirente = this.contServ.contrattoPerOfferta(idOfferta);

			this.fattServ.creaFattura(offerta.getImportoOfferta(), contrattoAcquirente, nFattureCliente);
			this.fattServ.creaFattura(offerta.getImportoOfferta(), contrattoProprietario, nFattureProprietario);
		}

		return "redirect:/offerte/gestioneOfferte";
	}
}