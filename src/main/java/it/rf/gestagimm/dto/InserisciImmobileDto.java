package it.rf.gestagimm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InserisciImmobileDto {

	@NotBlank(message = "Inserisci la descrizione")
	private String descrizioneImmobile;
	
	@NotNull(message = "Inserisci il numero di foglio")
	private Integer foglioImmobile;
	
	@NotNull(message = "Inserisci un numero di particella")
	private Integer particellaImmobile;
	
	@NotNull(message = "Inserisci un numero di subalterno")
	private Integer subalternoImmobile;
	
	@NotNull(message = "Inserisci il numero di bagni")
	private Integer nBagniImmobile;
	
	@NotNull(message = "Inserisci il numero di vani")
	private Integer nVaniImmobile;
	
	@NotNull(message = "Inserisci il numero di metri quadri")
	private Double mqImmobile;
	
	@NotNull(message = "Inserisci il piano dell'immobile")
	private Integer pianoImmobile;
	
	@NotNull(message = "Inserisci la destinazione d'uso")
	private Long idDestinazione;
	
	@NotNull(message = "Inserisci il valore dell'immobile")
	private Double valoreImmobile;
	
	@NotBlank(message = "Inserisci la via")
	private String via;
	
	@NotBlank(message = "Inserisci la regione")
	private String regione;
	
	@NotNull(message = "Inserisci il civico")
	private Integer civico;
	
	@NotNull(message = "Inserisci il cap")
	private Integer cap;
	
	@NotBlank(message = "Inserisci il comune")
	private String comune;
	
	@NotBlank(message = "Inserisci la provincia")
	private String provincia;

	public String getDescrizioneImmobile() {
		return descrizioneImmobile;
	}

	public void setDescrizioneImmobile(String descrizioneImmobile) {
		this.descrizioneImmobile = descrizioneImmobile;
	}

	public Integer getFoglioImmobile() {
		return foglioImmobile;
	}

	public void setFoglioImmobile(Integer foglioImmobile) {
		this.foglioImmobile = foglioImmobile;
	}

	public Integer getParticellaImmobile() {
		return particellaImmobile;
	}

	public void setParticellaImmobile(Integer particellaImmobile) {
		this.particellaImmobile = particellaImmobile;
	}

	public Integer getSubalternoImmobile() {
		return subalternoImmobile;
	}

	public void setSubalternoImmobile(Integer subalternoImmobile) {
		this.subalternoImmobile = subalternoImmobile;
	}

	public Integer getnBagniImmobile() {
		return nBagniImmobile;
	}

	public void setnBagniImmobile(Integer nBagniImmobile) {
		this.nBagniImmobile = nBagniImmobile;
	}

	public Integer getnVaniImmobile() {
		return nVaniImmobile;
	}

	public void setnVaniImmobile(Integer nVaniImmobile) {
		this.nVaniImmobile = nVaniImmobile;
	}

	public Double getMqImmobile() {
		return mqImmobile;
	}

	public void setMqImmobile(Double mqImmobile) {
		this.mqImmobile = mqImmobile;
	}

	public Integer getPianoImmobile() {
		return pianoImmobile;
	}

	public void setPianoImmobile(Integer pianoImmobile) {
		this.pianoImmobile = pianoImmobile;
	}

	public Long getIdDestinazione() {
		return idDestinazione;
	}

	public void setIdDestinazione(Long idDestinazione) {
		this.idDestinazione = idDestinazione;
	}

	public Double getValoreImmobile() {
		return valoreImmobile;
	}

	public void setValoreImmobile(Double valoreImmobile) {
		this.valoreImmobile = valoreImmobile;
	}

	public String getVia() {
		return via;
	}

	public void setVia(String via) {
		this.via = via;
	}

	public String getRegione() {
		return regione;
	}

	public void setRegione(String regione) {
		this.regione = regione;
	}

	public Integer getCivico() {
		return civico;
	}

	public void setCivico(Integer civico) {
		this.civico = civico;
	}

	public Integer getCap() {
		return cap;
	}

	public void setCap(Integer cap) {
		this.cap = cap;
	}

	public String getComune() {
		return comune;
	}

	public void setComune(String comune) {
		this.comune = comune;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public InserisciImmobileDto(@NotBlank(message = "Inserisci la descrizione") String descrizioneImmobile,
			@NotNull(message = "Inserisci il numero di foglio") Integer foglioImmobile,
			@NotNull(message = "Inserisci un numero di particella") Integer particellaImmobile,
			@NotNull(message = "Inserisci un numero di subalterno") Integer subalternoImmobile,
			@NotNull(message = "Inserisci il numero di bagni") Integer nBagniImmobile,
			@NotNull(message = "Inserisci il numero di vani") Integer nVaniImmobile,
			@NotNull(message = "Inserisci il numero di metri quadri") Double mqImmobile,
			@NotNull(message = "Inserisci il piano dell'immobile") Integer pianoImmobile,
			@NotNull(message = "Inserisci la destinazione d'uso") Long idDestinazione,
			@NotNull(message = "Inserisci il valore dell'immobile") Double valoreImmobile,
			@NotBlank(message = "Inserisci la via") String via,
			@NotBlank(message = "Inserisci la regione") String regione,
			@NotNull(message = "Inserisci il civico") Integer civico,
			@NotNull(message = "Inserisci il cap") Integer cap,
			@NotBlank(message = "Inserisci il comune") String comune,
			@NotBlank(message = "Inserisci la provincia") String provincia) {
		super();
		this.descrizioneImmobile = descrizioneImmobile;
		this.foglioImmobile = foglioImmobile;
		this.particellaImmobile = particellaImmobile;
		this.subalternoImmobile = subalternoImmobile;
		this.nBagniImmobile = nBagniImmobile;
		this.nVaniImmobile = nVaniImmobile;
		this.mqImmobile = mqImmobile;
		this.pianoImmobile = pianoImmobile;
		this.idDestinazione = idDestinazione;
		this.valoreImmobile = valoreImmobile;
		this.via = via;
		this.regione = regione;
		this.civico = civico;
		this.cap = cap;
		this.comune = comune;
		this.provincia = provincia;
	}
	
	public InserisciImmobileDto() {
		
	}
	
}
