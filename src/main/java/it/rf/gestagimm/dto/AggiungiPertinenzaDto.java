package it.rf.gestagimm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AggiungiPertinenzaDto {

	@NotNull(message = "Seleziona una pertinenza")
	private Long idPertinenza;
	
	@NotBlank(message = "Inserisci una descrizione")
	private String descrizionePertinenza;
	
	@NotNull(message = "Inserisci i metri quadri")
	private Double mqPertinenza;
	
	@NotNull(message = "Seleziona se è interno o esterno")
	private Boolean esterno;
	
	@NotNull(message = "Seleziona se è legittimo")
	private Boolean legittimo;

	public Long getIdPertinenza() {
		return idPertinenza;
	}

	public void setIdPertinenza(Long idPertinenza) {
		this.idPertinenza = idPertinenza;
	}

	public String getDescrizionePertinenza() {
		return descrizionePertinenza;
	}

	public void setDescrizionePertinenza(String descrizionePertinenza) {
		this.descrizionePertinenza = descrizionePertinenza;
	}

	public Double getMqPertinenza() {
		return mqPertinenza;
	}

	public void setMqPertinenza(Double mqPertinenza) {
		this.mqPertinenza = mqPertinenza;
	}

	public Boolean getEsterno() {
		return esterno;
	}

	public void setEsterno(Boolean esterno) {
		this.esterno = esterno;
	}

	public Boolean getLegittimo() {
		return legittimo;
	}

	public void setLegittimo(Boolean legittimo) {
		this.legittimo = legittimo;
	}

	public AggiungiPertinenzaDto(@NotNull(message = "Seleziona una pertinenza") Long idPertinenza,
			@NotBlank(message = "Inserisci una descrizione") String descrizionePertinenza,
			@NotNull(message = "Inserisci i metri quadri") Double mqPertinenza,
			@NotNull(message = "Seleziona se è interno o esterno") Boolean esterno,
			@NotNull(message = "Seleziona se è legittimo") Boolean legittimo) {
		super();
		this.idPertinenza = idPertinenza;
		this.descrizionePertinenza = descrizionePertinenza;
		this.mqPertinenza = mqPertinenza;
		this.esterno = esterno;
		this.legittimo = legittimo;
	}
	
	public AggiungiPertinenzaDto() {
		// TODO Auto-generated constructor stub
	}
	
}
