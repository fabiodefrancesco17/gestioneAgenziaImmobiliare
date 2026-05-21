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

import it.rf.gestagimm.dto.AggiungiPertinenzaDto;
import it.rf.gestagimm.dto.ContieneDTO;
import it.rf.gestagimm.dto.FissaAppuntamentoContrattoDto;
import it.rf.gestagimm.dto.FissaDettagliDto;
import it.rf.gestagimm.dto.InserisciImmobileDto;
import it.rf.gestagimm.model.Appuntamento;
import it.rf.gestagimm.model.Cliente;
import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.DestinazioneUso;
import it.rf.gestagimm.model.Format;
import it.rf.gestagimm.model.Immobile;
import it.rf.gestagimm.model.Indirizzo;
import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.model.Pertinenza;
import it.rf.gestagimm.model.Slot;
import it.rf.gestagimm.model.StatoAppuntamento;
import it.rf.gestagimm.model.TipoContratto;
import it.rf.gestagimm.service.AppuntamentoService;
import it.rf.gestagimm.service.ClienteService;
import it.rf.gestagimm.service.ContieneService;
import it.rf.gestagimm.service.ContraeService;
import it.rf.gestagimm.service.ContrattoService;
import it.rf.gestagimm.service.DestinazioneUsoService;
import it.rf.gestagimm.service.FormatService;
import it.rf.gestagimm.service.GestitoService;
import it.rf.gestagimm.service.ImmobileService;
import it.rf.gestagimm.service.IndirizzoService;
import it.rf.gestagimm.service.PertinenzaService;
import it.rf.gestagimm.service.SlotService;
import it.rf.gestagimm.service.StatoAppuntamentoService;
import it.rf.gestagimm.service.StatoContrattoService;
import it.rf.gestagimm.service.TipoContrattoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/immobili")
public class ImmobileController {

	@Autowired
	private ContrattoService contServ;

	@Autowired
	private PertinenzaService pertServ;

	@Autowired
	private DestinazioneUsoService destServ;

	@Autowired
	private ImmobileService immServ;

	@Autowired
	private ContieneService contieneServ;

	@Autowired
	private IndirizzoService indServ;
	
	@Autowired
	private ClienteService cliServ;

	@Autowired
	private TipoContrattoService tipoContServ;

	@Autowired
	private ContraeService contraeServ;

	@Autowired
	private GestitoService gestServ;

	@Autowired
	private AppuntamentoService appServ;

	@Autowired
	private FormatService formServ;

	@Autowired
	private StatoContrattoService statoContServ;

	@Autowired
	private SlotService slotServ;

	@Autowired
	private StatoAppuntamentoService statoAppServ;

	@GetMapping("/censimentoImmobile")
	public String vaiCensimentoImmobile(Model m, HttpSession session) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaImmobili", this.immServ.listaImmobiliDisponibili());
		m.addAttribute("listaDestinazioni", this.destServ.listaDestinazioni());

		return "censimentoImmobile";
	}

	@PostMapping("/inserisciImmobile")
	public String inserisciImmobile(@Valid InserisciImmobileDto dto, BindingResult result, RedirectAttributes rd, HttpSession session) {

		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/immobili/censimentoImmobile";
		}
		
		DestinazioneUso destinazione = this.destServ.trovaDestinazione(dto.getIdDestinazione());

		Indirizzo indirizzo = this.indServ.creaIndirizzo(dto.getVia(), dto.getRegione(), dto.getCivico(), dto.getCap(), dto.getComune(), dto.getProvincia());

		this.immServ.creaImmobile(dto.getDescrizioneImmobile(),
										 dto.getFoglioImmobile(), 
										 dto.getParticellaImmobile(), 
										 dto.getSubalternoImmobile(), 
										 dto.getnBagniImmobile(), 
										 dto.getnVaniImmobile(), 
										 dto.getMqImmobile(), 
										 dto.getPianoImmobile(), 
										 destinazione,
										 dto.getValoreImmobile(),
										 indirizzo);

		return "redirect:/immobili/censimentoImmobile";
	}

	@PostMapping("/selezionaImmobile")
	public String selezionaImmobile(@RequestParam Long idImmobile, HttpSession session) {

		Immobile imm = this.immServ.trovaImmobile(idImmobile);

		Contratto contratto = (Contratto) session.getAttribute("contratto");

		this.contServ.associaImmobileEsistente(imm, contratto.getIdContratto());

		session.setAttribute("immobile", imm);

		return "redirect:/immobili/dettagliContratto?idImmobile=" + idImmobile;
	}

	@GetMapping("/gestionePertinenze")
	public String vaiGestionePertinenze(HttpSession session, Model m, @RequestParam Long idImmobile) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Immobile immobile = this.immServ.trovaImmobile(idImmobile);

		session.setAttribute("idImmobile", idImmobile);
		
		List<ContieneDTO> listaPertinenzeImmobile = this.contieneServ.pertinenzeAppartamento(immobile.getIdImmobile());

		m.addAttribute("listaPertinenze", this.pertServ.listaPertinenze());
		m.addAttribute("listaPertinenzeImmobile", listaPertinenzeImmobile);

		return "gestionePertinenze";
	}

	@PostMapping("/aggiungiPertinenza")
	public String aggiungiPertinenza(@Valid AggiungiPertinenzaDto dto,
											BindingResult result,
											Model m,
											HttpSession session,
											RedirectAttributes rd) {

		Long idImmobile = (Long) session.getAttribute("idImmobile");
		
		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/immobili/gestionePertinenze?idImmobile=" + idImmobile;
		}
		
		Immobile immobile = this.immServ.trovaImmobile(idImmobile);

		Pertinenza p = this.pertServ.cercaPertinenza(dto.getIdPertinenza());

		this.contieneServ.creaContiene(dto.getDescrizionePertinenza(), dto.getMqPertinenza(), dto.getEsterno(), dto.getLegittimo(), immobile, p);

		return "redirect:/immobili/gestionePertinenze?idImmobile=" + idImmobile;	
	}

	@GetMapping("/venditaImmobile")
	public String vaiVenditaImmobile(HttpSession session, Model m) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		m.addAttribute("listaImmobili", this.immServ.trovaImmobiliConContrattoDisponibili());

		return "venditaImmobile";
	}

	@GetMapping("/visualizzaImmobili")
	public String vaiVisualizzaImmobili(HttpSession session, Model m) {

		m.addAttribute("listaImmobili", this.immServ.listaImmobiliDisponibili());

		return "visualizzaImmobili";
	}

	@PostMapping("/dettaglioImmobile")
	public String vediDettagliImmobile(HttpSession session, @RequestParam Long idImmobile){

		session.setAttribute("immobile", this.immServ.trovaImmobile(idImmobile));
		session.setAttribute("listaContiene", this.contieneServ.pertinenzeAppartamento(idImmobile));

		return "redirect:/immobili/dettaglioImmobile";
	}

	@GetMapping("/dettaglioImmobile")
	public String vaiDettaglioImmobile(HttpSession session, Model m) {

		m.addAttribute("immobile", session.getAttribute("immobile"));
		m.addAttribute("listaContiene", session.getAttribute("listaContiene"));

		return "dettaglioImmobile";
	}
	
	@GetMapping("/dettagliContratto")
	public String vaiDettagliContratto(HttpSession session, Model m, @RequestParam Long idImmobile) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Format format = this.formServ.trovaFormat(2L);

		session.setAttribute("idImmobile", idImmobile);
		
		m.addAttribute("tipiContratto", this.tipoContServ.listaContrattiFormat(format));
		m.addAttribute("cliente", this.cliServ.listaClienti());

		return "dettagliContratto";
	}

	@GetMapping("/dettagliContrattoAcquirente")
	public String vaiDettagliContrattoAcquirente(HttpSession session, Model m, @RequestParam Long idImmobile, Long idTipoContratto) {

		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");

		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		session.setAttribute("idImmobile", idImmobile);
		
		m.addAttribute("tipiContratto", this.tipoContServ.listaContrattiAcquirente(idTipoContratto - 1));
		m.addAttribute("cliente", this.cliServ.listaClienti());

		return "dettagliContrattoAcquirente";
	}

	@GetMapping("/fissaAppuntamento")
	public String vaiFissaAppuntamento(HttpSession session, Model m) {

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
			return "redirect:/immobili/fissaAppuntamento";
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
			return "redirect:/immobili/fissaAppuntamento";
		}
		
		if(ope == null) {
			return "redirect:/login/loginOperatore";
		}

		Slot slot = this.slotServ.trovaSlot(dto.getIdDurata());
		StatoAppuntamento stato = this.statoAppServ.trovaStato(1L);

		Appuntamento appuntamento = this.appServ.creaAppuntamento(dto.getOraInizio(), dto.getDataAppuntamento(), dto.getNote(), slot, ope.getIdOperatore(), stato);

		if(appuntamento == null) {
			rd.addFlashAttribute("messaggio", "Orario non disponibile");
			return "redirect:/immobili/fissaAppuntamento";
		}

		Contratto contratto = this.contServ.trovaContratto(dto.getIdContratto());

		this.gestServ.creaGestito(appuntamento, ope, contratto, true);

		return "redirect:/appuntamenti/gestioneAppuntamenti";
	}

	@PostMapping("/fissaDettagli")
	public String fissaDettagli(@Valid FissaDettagliDto dto,
									  BindingResult result,
									  HttpSession session,
									  RedirectAttributes rd) {

		Long idImmobile = (Long) session.getAttribute("idImmobile");
		
		if(result.hasErrors()) {
			rd.addFlashAttribute("messaggio", result.getFieldError().getDefaultMessage());
			return "redirect:/immobili/dettagliContratto?idImmobile=" + idImmobile;
		}
		
		Operatore ope = (Operatore) session.getAttribute("operatoreLoggato");
		
		TipoContratto tipoContratto = this.tipoContServ.trovaTipoContratto(dto.getIdTipoContratto());
		Immobile immobile = this.immServ.trovaImmobile(idImmobile);

		Contratto contratto = this.contServ.creaContratto(immobile, tipoContratto, LocalDate.now(), dto.getDataFine(), dto.getPercentuale(), this.statoContServ.trovaStatoContratto(1L));

		Cliente cliente = this.cliServ.trovaCliente(dto.getIdCliente());

		this.contraeServ.creaContrae(cliente, contratto);

		if(dto.getIdTipoContratto() == 8 || dto.getIdTipoContratto() == 7) {
			session.setAttribute("contratto", contratto);

			return "redirect:/immobili/fissaAppuntamento";
		}

		this.gestServ.creaGestito(this.appServ.trovaAppuntamento(1L), ope, contratto, false);

		return "redirect:/immobili/censimentoImmobile";
	}
}