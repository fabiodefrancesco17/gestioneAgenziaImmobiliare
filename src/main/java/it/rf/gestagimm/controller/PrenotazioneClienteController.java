package it.rf.gestagimm.controller;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.AppuntamentoService;
import it.rf.gestagimm.service.ContraeService;
import it.rf.gestagimm.service.ContrattoService;
import it.rf.gestagimm.service.GestitoService;
import it.rf.gestagimm.service.ImmobileService;
import it.rf.gestagimm.service.OperatoreService;
import it.rf.gestagimm.service.SlotService;
import it.rf.gestagimm.service.StatoAppuntamentoService;
import it.rf.gestagimm.service.TipoContrattoService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/prenotazioni")
public class PrenotazioneClienteController {

	@Autowired
	private OperatoreService opeServ;

	@Autowired
	private AppuntamentoService appServ;

	@Autowired
	private SlotService slotServ;

	@Autowired
	private StatoAppuntamentoService statoAppServ;

	@Autowired
	private TipoContrattoService tipoContServ;

	@Autowired
	private ImmobileService immServ;

	@Autowired
	private ContrattoService contServ;

	@Autowired
	private GestitoService gestServ;

	@Autowired
	private ContraeService contraeServ;

	@GetMapping("/prenotaAppuntamento")
	public String vaiPrenotaAppuntamento(HttpSession session, Model m) {

		Cliente cli = (Cliente) session.getAttribute("clienteLoggato");

		if(cli == null) {
			return "redirect:/login/loginCliente";
		}

		m.addAttribute("dataAppuntamento", null);
		m.addAttribute("listaOperatori", this.opeServ.listaOperatori());

		return "prenotaAppuntamento";
	}

	@PostMapping("/prenotaAppuntamentoData")
	public String prenotaAppuntamentoData(@RequestParam LocalDate dataAppuntamento,
										  @RequestParam Long idOperatore,
										  HttpSession session,
										  Model m,
										  RedirectAttributes rd) {

		Cliente cli = (Cliente) session.getAttribute("clienteLoggato");

		if(cli == null) {
			return "redirect:/login/loginCliente";
		}

		Operatore operatore = this.opeServ.trovaOperatore(idOperatore);

		m.addAttribute("dataAppuntamento", dataAppuntamento);
		m.addAttribute("idOperatore", idOperatore);
		m.addAttribute("operatoreSelezionato", operatore);
		m.addAttribute("listaOperatori", this.opeServ.listaOperatori());
		m.addAttribute("listaAppuntamenti", this.appServ.listaAppuntamentiPerDataEOperatore(dataAppuntamento, idOperatore));
		m.addAttribute("listaOrari", this.appServ.fasceDisponibiliPerOperatore(dataAppuntamento, idOperatore));
		m.addAttribute("listaSlot", this.slotServ.listaSlot());

		return "prenotaAppuntamento";
	}

	@PostMapping("/prenotaAppuntamentoConferma")
	public String prenotaAppuntamentoConferma(@RequestParam LocalDate dataAppuntamento,
											  @RequestParam Long idOperatore,
											  @RequestParam LocalTime oraInizio,
											  @RequestParam Long idDurata,
											  @RequestParam String note,
											  HttpSession session,
											  RedirectAttributes rd,
											  Model m) {

		Cliente cliente = (Cliente) session.getAttribute("clienteLoggato");

		if(cliente == null) {
			return "redirect:/login/loginCliente";
		}

		Operatore operatore = this.opeServ.trovaOperatore(idOperatore);

		Slot slot = this.slotServ.trovaSlot(idDurata);

		StatoAppuntamento stato = this.statoAppServ.trovaStato(2L);

		Appuntamento appuntamento = this.appServ.creaAppuntamento(oraInizio, dataAppuntamento, note, slot, operatore.getIdOperatore(), stato);

		if(appuntamento == null) {
			m.addAttribute("messaggio", "Orario non disponibile");
			m.addAttribute("dataAppuntamento", dataAppuntamento);
			m.addAttribute("idOperatore", idOperatore);
			m.addAttribute("operatoreSelezionato", operatore);
			m.addAttribute("listaOperatori", this.opeServ.listaOperatori());
			m.addAttribute("listaAppuntamenti", this.appServ.listaAppuntamentiPerDataEOperatore(dataAppuntamento, idOperatore));
			m.addAttribute("listaOrari", this.appServ.fasceDisponibiliPerOperatore(dataAppuntamento, idOperatore));
			m.addAttribute("listaSlot", this.slotServ.listaSlot());

			return "prenotaAppuntamento";
		}

		TipoContratto tipo = this.tipoContServ.trovaTipoContratto(1L);

		Immobile immobile = this.immServ.trovaImmobile(1L);

		Contratto cont = this.contServ.creaContrattoVuoto(tipo, immobile);

		this.gestServ.creaGestito(appuntamento, operatore, cont, false);

		this.contraeServ.creaContrae(cliente, cont);

		return "redirect:/login/homeCliente";
	}

	@GetMapping("/statoAppuntamentiCliente")
	public String vaiStatoAppuntamentiCliente(HttpSession session, Model m) {

		Cliente cli = (Cliente) session.getAttribute("clienteLoggato");

		if(cli == null) {
			return "redirect:/login/loginCliente";
		}

		m.addAttribute("listaAppuntamenti", this.appServ.listaAppuntamentiCliente(LocalDate.now(), cli.getIdCliente()));

		return "statoAppuntamentiCliente";
	}
}