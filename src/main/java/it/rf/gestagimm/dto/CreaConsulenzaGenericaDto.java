package it.rf.gestagimm.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class CreaConsulenzaGenericaDto {

	@NotNull(message = "inserisci un cliente")
	private Long idCliente;
	
	@NotNull(message = "inserisci una data")
	private LocalDate dataAppuntamento;

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public LocalDate getDataAppuntamento() {
		return dataAppuntamento;
	}

	public void setDataAppuntamento(LocalDate dataAppuntamento) {
		this.dataAppuntamento = dataAppuntamento;
	}

	public CreaConsulenzaGenericaDto(@NotNull Long idCliente, @NotNull LocalDate dataAppuntamento) {
		super();
		this.idCliente = idCliente;
		this.dataAppuntamento = dataAppuntamento;
	}
	
	public CreaConsulenzaGenericaDto() {
		
	}
	
}
