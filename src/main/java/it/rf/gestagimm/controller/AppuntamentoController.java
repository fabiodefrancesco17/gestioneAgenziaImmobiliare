package it.rf.gestagimm.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.rf.gestagimm.dto.CreaConsulenzaGenericaDto;
import it.rf.gestagimm.dto.FissaAppuntamentoContrattoDto;
import it.rf.gestagimm.dto.FissaAppuntamentoGenericoDto;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.AppuntamentoService;
import it.rf.gestagimm.service.ClienteService;
import it.rf.gestagimm.service.ContieneService;
import it.rf.gestagimm.service.ContraeService;
import it.rf.gestagimm.service.ContrattoService;
import it.rf.gestagimm.service.GestitoService;
import it.rf.gestagimm.service.ImmobileService;
import it.rf.gestagimm.service.SlotService;
import it.rf.gestagimm.service.StatoAppuntamentoService;
import it.rf.gestagimm.service.StatoContrattoService;
import it.rf.gestagimm.service.TipoContrattoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/appuntamenti")
public class AppuntamentoController {

	@Autowired
	private ClienteService cliServ;

	@Autowired
	private TipoContrattoService tipoContServ;

	@Autowired
	private ContrattoService contServ;

	@Autowired
	private ContraeService contraeServ;

	@Autowired
	private GestitoService gestServ;

	@Autowired
	private AppuntamentoService appServ;

	@Autowired
	private ImmobileService immServ;

	@Autowired
	private SlotService slotServ;

	@Autowired
	private StatoAppuntamentoService statoAppServ;

	@Autowired
	private StatoContrattoService statoContServ;

	@Autowired
	private ContieneService contieneServ;
	
	@GetMapping("/visualizzaAppuntamento")
	public String vaiVisualizzaAppuntamento(@RequestParam Long idAppuntamento, Model m, HttpSession session) {
		
		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");
		
		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}
		
		m.addAttribute("listaTipiContratto", this.tipoContServ.listaTipiContratto());
		m.addAttribute("appuntamento", this.appServ.trovaAppuntamento(idAppuntamento));
		m.addAttribute("immobile", this.immServ.trovaImmobilePerAppuntamento(idAppuntamento));
		m.addAttribute("listaContiene", this.contieneServ.trovaContienePerAppuntamento(idAppuntamento)); 
		m.addAttribute("cliente", this.cliServ.trovaClientePerAppuntamento(idAppuntamento));
		
		return "visualizzaAppuntamento";
	}
	
	@PostMapping("/cercaAppuntamento")
	public String cercaAppuntamento(@RequestParam(required = false) LocalDate dataAppuntamento, HttpSession session, RedirectAttributes rd) {
		
		if(dataAppuntamento == null) {
			rd.addFlashAttribute("messaggio", "Inserisci la data da cercare");
			return "redirect:/appuntamenti/gestioneAppuntamenti";
		}
		
		Operatore operatore = (Operatore) session.getAttribute("operatoreLoggato");
		
		if(operatore == null) {
			return "redirect:/login/loginOperatore";
		}
		
		rd.addFlashAttribute("listaAppuntamenti", this.appServ.listaAppuntamentiOperatore(operatore.getIdOperatore(), dataAppuntamento));
		return "redirect:/appuntamenti/gestioneAppuntamenti";
	}
	
	@GetMapping("/gestioneAppuntamenti")
	public String vaiGestioneAppuntamenti(Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaStati", this.statoAppServ.listaStatiAppuntamento());
		m.addAttribute("listaClienti", this.cliServ.listaClienti());
		m.addAttribute("listaTipiContratto", this.tipoContServ.listaTipiContratto());

		return "gestioneAppuntamenti";
	}

	@GetMapping("/fissaAppuntamento")
	public String vaiFissaAppuntamentoo(HttpSession session, Model m) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Contratto contratto = (Contratto) session.getAttribute("contratto");

		m.addAttribute("idContratto", contratto.getIdContratto());
		m.addAttribute("dataAppuntamento", null);

		return "fissaAppuntamento";
	}

	@PostMapping("/caricaDatiAppuntamentoContratto")
	public String caricaDatiAppuntamentoContratto(@RequestParam Long idContratto,
												  @RequestParam(required = false) LocalDate dataAppuntamento,
												  HttpSession session,
												  Model m,
												  RedirectAttributes rd) {

		if(dataAppuntamento == null) {
			rd.addFlashAttribute("messaggio", "Inserisci una data");
			return "redirect:/appuntamenti/fissaAppuntamento";
		}
		
		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Contratto contratto = this.contServ.trovaContratto(idContratto);
		
		List<Appuntamento> listaAppuntamenti;
		List<LocalTime> listaOrari;
		
		if(contratto.getTipoContrattoC().getIdTipoContratto() == 7 || contratto.getTipoContrattoC().getIdTipoContratto() == 8) {
			listaAppuntamenti = this.appServ.listaAppuntamentiPerDataOperatoreoImmobile(dataAppuntamento, ope.getIdOperatore(), contratto.getImmobileContratto().getIdImmobile());
			listaOrari = this.appServ.fasceDisponibiliPerOperatoreOImmobile(dataAppuntamento, ope.getIdOperatore(), contratto.getImmobileContratto().getIdImmobile());
		}else {
			listaAppuntamenti = this.appServ.listaAppuntamentiPerDataEOperatore(dataAppuntamento, ope.getIdOperatore());
			listaOrari = this.appServ.fasceDisponibiliPerOperatore(dataAppuntamento, ope.getIdOperatore());
		}
		
		List<Slot> listaSlot = this.slotServ.listaSlot();

		m.addAttribute("idContratto", idContratto);
		m.addAttribute("dataAppuntamento", dataAppuntamento);
		m.addAttribute("listaAppuntamenti", listaAppuntamenti);
		m.addAttribute("listaOrari", listaOrari);
		m.addAttribute("listaSlot", listaSlot);

		return "fissaAppuntamento";
	}

	@PostMapping("/fissaAppuntamentoContratto")
	public String fissaAppuntamentoContratto(@Valid FissaAppuntamentoContrattoDto dto,
											 BindingResult result,
											 HttpSession session,
											 RedirectAttributes rd) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/appuntamenti/fissaAppuntamento";
		}
		
		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Slot slot = this.slotServ.trovaSlot(dto.getIdDurata());
		StatoAppuntamento stato = this.statoAppServ.trovaStato(1L);

		Appuntamento appuntamento = this.appServ.creaAppuntamento(dto.getOraInizio(), dto.getDataAppuntamento(), dto.getNote(), slot, ope.getIdOperatore(), stato);

		if(appuntamento == null) {
			rd.addFlashAttribute("messaggio", "Orario non disponibile");
			return "redirect:/appuntamenti/fissaAppuntamento";
		}

		Contratto contratto = this.contServ.trovaContratto(dto.getIdContratto());
		this.gestServ.creaGestito(appuntamento, ope, contratto, true);

		return "redirect:/appuntamenti/gestioneAppuntamenti";
	}

	@PostMapping("/fissaAppuntamento")
	public String fissaAppuntamento(HttpSession session, 
									@RequestParam LocalDate dataAppuntamento, 
									Long idAppuntamento, 
									Long idCliente,
									LocalTime oraInizio,
									Long idDurata,
									String note, 
									Integer oraAppuntamento,
									RedirectAttributes rd) {

		Appuntamento app = this.appServ.trovaAppuntamento(idAppuntamento);

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Slot slot = this.slotServ.trovaSlot(idDurata);

		StatoAppuntamento stato = this.statoAppServ.trovaStato(1L);

		if(this.appServ.popolaAppuntamento(oraInizio, dataAppuntamento, note, slot, app, ope.getIdOperatore(), stato) == null){
			rd.addFlashAttribute("messaggio", "errore");
			return "redirect:/appuntamenti/fissaAppuntamento";
		}

		return "redirect:/immobili/censimentoImmobile";
	}

	@GetMapping("/gestioneAppuntamento")
	public String vaiGestioneAppuntamento(HttpSession session, Model m, @RequestParam Long idImmobile) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("idImmobile", idImmobile);

		return "gestioneAppuntamento";
	}

	@PostMapping("/creaConsulenzaGenerica")
	public String creaConsulenzaGenerica(@Valid CreaConsulenzaGenericaDto dto,
										 BindingResult result, 
										 HttpSession session, 
										 RedirectAttributes rd) {

		if(result.hasErrors()) {
			rd.addFlashAttribute("errore", result.getFieldError().getDefaultMessage());
			return "redirect:/appuntamenti/gestioneAppuntamenti";
		}
		
		session.setAttribute("dataAppuntamento", dto.getDataAppuntamento());
		session.setAttribute("cliente", this.cliServ.trovaCliente(dto.getIdCliente()));

		return "redirect:/appuntamenti/fissaAppuntamentoGenerico";
	}

	@GetMapping("/fissaAppuntamentoGenerico")
	public String vaiFissaAppuntamento(HttpSession session, Model m) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		LocalDate dataAppuntamento = (LocalDate) session.getAttribute("dataAppuntamento");

		m.addAttribute("listaOrari", this.appServ.fasceDisponibiliPerOperatore(dataAppuntamento, ope.getIdOperatore()));
		m.addAttribute("listaAppuntamenti", this.appServ.listaAppuntamentiPerDataEOperatore(dataAppuntamento, ope.getIdOperatore()));
		m.addAttribute("dataAppuntamento", session.getAttribute("dataAppuntamento"));
		m.addAttribute("listaSlot", this.slotServ.listaSlot());
		m.addAttribute("cliente", session.getAttribute("cliente"));

		return "fissaAppuntamentoGenerico";

	}

	@PostMapping("/fissaAppuntamentoGenerico")
	public String fissaAppuntamentoGenerico(@Valid FissaAppuntamentoGenericoDto dto,
											BindingResult result,
											HttpSession session,
											RedirectAttributes rd) {

		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/appuntamenti/fissaAppuntamentoGenerico";
		}
		
		Operatore operatore = (Operatore) session.getAttribute("operatoreLoggato");

		if(operatore == null) {
			return "redirect:/login/loginOperatore";
		}

		StatoAppuntamento stato = this.statoAppServ.trovaStato(1L);

		Slot slot = this.slotServ.trovaSlot(dto.getIdDurata());
		Appuntamento appuntamento = this.appServ.creaAppuntamento(dto.getOraInizio(), dto.getDataAppuntamento(), dto.getNote(), slot, operatore.getIdOperatore(), stato);

		if(appuntamento == null) {

			rd.addFlashAttribute("messaggio", "Orario non disponibile!");
			return "redirect:/appuntamenti/fissaAppuntamentoGenerico";
		}

		Cliente cliente = this.cliServ.trovaCliente(dto.getIdCliente());
		TipoContratto tipoCont = this.tipoContServ.trovaTipoContratto(1L);

		Immobile imm = this.immServ.trovaImmobile(1L);

		Contratto contratto = this.contServ.creaContrattoSede(imm, tipoCont, dto.getDataAppuntamento(), this.statoContServ.trovaStatoContratto(1L));

		this.gestServ.creaGestito(appuntamento, operatore, contratto, false);

		this.contraeServ.creaContrae(cliente, contratto);

		return "redirect:/appuntamenti/gestioneAppuntamenti";
	}
	
	@PostMapping("/accettaAppuntamento")
	public String accettaAppuntamento(@RequestParam Long idAppuntamento, Long idStatoAppuntamento) {
		
		StatoAppuntamento stato = this.statoAppServ.trovaStato(idStatoAppuntamento);
		
		Appuntamento app = this.appServ.trovaAppuntamento(idAppuntamento);
		
		this.appServ.cambiaStato(app, stato);
		
		return "redirect:/appuntamenti/gestioneAppuntamenti";
	}
}