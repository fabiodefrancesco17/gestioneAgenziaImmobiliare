package it.rf.gestagimm.dto;

import jakarta.validation.constraints.NotNull;

public class AggiungiCollaborazioneDto {

	@NotNull(message = "inserisci un importo")
	private Double importo;
	
	@NotNull(message = "inserisci un operatore da aggiungere")
	private Long idOperatoreEsterno;

	public Double getImporto() {
		return importo;
	}

	public void setImporto(Double importo) {
		this.importo = importo;
	}

	public Long getIdOperatoreEsterno() {
		return idOperatoreEsterno;
	}

	public void setIdOperatoreEsterno(Long idOperatoreEsterno) {
		this.idOperatoreEsterno = idOperatoreEsterno;
	}

	public AggiungiCollaborazioneDto(@NotNull Double importo, @NotNull Long idOperatoreEsterno) {
		super();
		this.importo = importo;
		this.idOperatoreEsterno = idOperatoreEsterno;
	}
	
	public AggiungiCollaborazioneDto() {
		
	}
	
}
