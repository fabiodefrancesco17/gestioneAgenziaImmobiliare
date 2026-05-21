package it.rf.gestagimm.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class FissaDettagliDto {

	@NotNull(message = "Seleziona un cliente") 
	private Long idCliente;
	 
	@NotNull(message = "Seleziona un tipo di contratto")
	private Long idTipoContratto;
	 
	@NotNull(message = "Inserisci una percentuale")
	private Double percentuale; 
	 
	@NotNull(message = "Inserisci una data di fine contratto")
	private LocalDate dataFine;

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public Long getIdTipoContratto() {
		return idTipoContratto;
	}

	public void setIdTipoContratto(Long idTipoContratto) {
		this.idTipoContratto = idTipoContratto;
	}

	public Double getPercentuale() {
		return percentuale;
	}

	public void setPercentuale(Double percentuale) {
		this.percentuale = percentuale;
	}

	public LocalDate getDataFine() {
		return dataFine;
	}

	public void setDataFine(LocalDate dataFine) {
		this.dataFine = dataFine;
	}

	public FissaDettagliDto(@NotNull(message = "Seleziona un cliente") Long idCliente,
			@NotNull(message = "Seleziona un tipo di contratto") Long idTipoContratto,
			@NotNull(message = "Inserisci una percentuale") Double percentuale,
			@NotNull(message = "Inserisci una data di fine contratto") LocalDate dataFine) {
		super();
		this.idCliente = idCliente;
		this.idTipoContratto = idTipoContratto;
		this.percentuale = percentuale;
		this.dataFine = dataFine;
	}
	
	public FissaDettagliDto() {
		// TODO Auto-generated constructor stub
	}
	
}
