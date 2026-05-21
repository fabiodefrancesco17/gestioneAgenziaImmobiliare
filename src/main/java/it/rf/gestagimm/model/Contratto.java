package it.rf.gestagimm.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="contratto")
public class Contratto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idContratto;
	
	@Column
	private LocalDate dataStipulaContratto;
	
	@Column
	private LocalDate dataFineContratto;
	
	@Column
	private Double percentualeConcordataContratto;
	
	@Column
	private Double importoContratto;
	
	@OneToMany(mappedBy = "contrattoGestito")
	private List<Gestito> elencoGestioneContratto;
	
	@OneToMany(mappedBy = "contrattoOfferta")
	private List<Offerta> elencoOfferteContratto;
	
	@ManyToOne
	@JoinColumn(name = "idTipoContratto")
	private TipoContratto tipoContrattoC;
	
	@OneToMany(mappedBy = "contrattoContrae")
	private List<Contrae> elencoContraeContratto;
	
	@OneToMany(mappedBy = "contrattoCollaborazione")
	private List<Collaborazione> elencoCollaborazioneContratto;

	@ManyToOne
	@JoinColumn(name = "idImmobile")
	private Immobile immobileContratto;
	
	@OneToMany(mappedBy = "contrattoFattura")
	private List<Fattura> elencoFattureEmesseContratto;
	
	@ManyToOne
	@JoinColumn(name = "idStatoContratto")
	private StatoContratto statoContrattoContratto;
	
	public Contratto(Long idContratto, LocalDate dataStipulaContratto, LocalDate dataFineContratto,
			Double percentualeConcordataContratto, Double importoContratto, List<Gestito> elencoGestioneContratto,
			List<Offerta> elencoOfferteContratto, TipoContratto tipoContrattoC, List<Contrae> elencoContraeContratto,
			List<Collaborazione> elencoCollaborazioneContratto, Immobile immobileContratto,
			List<Fattura> elencoFattureEmesseContratto, StatoContratto statoContrattoContratto) {
		super();
		this.idContratto = idContratto;
		this.dataStipulaContratto = dataStipulaContratto;
		this.dataFineContratto = dataFineContratto;
		this.percentualeConcordataContratto = percentualeConcordataContratto;
		this.importoContratto = importoContratto;
		this.elencoGestioneContratto = elencoGestioneContratto;
		this.elencoOfferteContratto = elencoOfferteContratto;
		this.tipoContrattoC = tipoContrattoC;
		this.elencoContraeContratto = elencoContraeContratto;
		this.elencoCollaborazioneContratto = elencoCollaborazioneContratto;
		this.immobileContratto = immobileContratto;
		this.elencoFattureEmesseContratto = elencoFattureEmesseContratto;
		this.statoContrattoContratto = statoContrattoContratto;
	}

	public Long getIdContratto() {
		return idContratto;
	}

	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
	}

	public LocalDate getDataStipulaContratto() {
		return dataStipulaContratto;
	}

	public void setDataStipulaContratto(LocalDate dataStipulaContratto) {
		this.dataStipulaContratto = dataStipulaContratto;
	}

	public LocalDate getDataFineContratto() {
		return dataFineContratto;
	}

	public void setDataFineContratto(LocalDate dataFineContratto) {
		this.dataFineContratto = dataFineContratto;
	}

	public Double getPercentualeConcordataContratto() {
		return percentualeConcordataContratto;
	}

	public void setPercentualeConcordataContratto(Double percentualeConcordataContratto) {
		this.percentualeConcordataContratto = percentualeConcordataContratto;
	}

	public Double getImportoContratto() {
		return importoContratto;
	}

	public void setImportoContratto(Double importoContratto) {
		this.importoContratto = importoContratto;
	}

	public List<Gestito> getElencoGestioneContratto() {
		return elencoGestioneContratto;
	}

	public void setElencoGestioneContratto(List<Gestito> elencoGestioneContratto) {
		this.elencoGestioneContratto = elencoGestioneContratto;
	}

	public List<Offerta> getElencoOfferteContratto() {
		return elencoOfferteContratto;
	}

	public void setElencoOfferteContratto(List<Offerta> elencoOfferteContratto) {
		this.elencoOfferteContratto = elencoOfferteContratto;
	}

	public TipoContratto getTipoContrattoC() {
		return tipoContrattoC;
	}

	public void setTipoContrattoC(TipoContratto tipoContrattoC) {
		this.tipoContrattoC = tipoContrattoC;
	}

	public List<Contrae> getElencoContraeContratto() {
		return elencoContraeContratto;
	}

	public void setElencoContraeContratto(List<Contrae> elencoContraeContratto) {
		this.elencoContraeContratto = elencoContraeContratto;
	}

	public List<Collaborazione> getElencoCollaborazioneContratto() {
		return elencoCollaborazioneContratto;
	}

	public void setElencoCollaborazioneContratto(List<Collaborazione> elencoCollaborazioneContratto) {
		this.elencoCollaborazioneContratto = elencoCollaborazioneContratto;
	}

	public Immobile getImmobileContratto() {
		return immobileContratto;
	}

	public void setImmobileContratto(Immobile immobileContratto) {
		this.immobileContratto = immobileContratto;
	}

	public List<Fattura> getElencoFattureEmesseContratto() {
		return elencoFattureEmesseContratto;
	}

	public void setElencoFattureEmesseContratto(List<Fattura> elencoFattureEmesseContratto) {
		this.elencoFattureEmesseContratto = elencoFattureEmesseContratto;
	}

	public StatoContratto getStatoContrattoContratto() {
		return statoContrattoContratto;
	}

	public void setStatoContrattoContratto(StatoContratto statoContrattoContratto) {
		this.statoContrattoContratto = statoContrattoContratto;
	}

	public Contratto() {
		
	}
	
}
