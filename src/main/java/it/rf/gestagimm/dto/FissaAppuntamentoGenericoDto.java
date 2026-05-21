package it.rf.gestagimm.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FissaAppuntamentoGenericoDto {

	@NotNull(message = "cliente non presente, riprova")
	private Long idCliente; 
	
	@NotNull(message = "data non presente, riprova")
	private LocalDate dataAppuntamento; 
	
	@NotNull(message = "inserisci un'ora di inizio")
	private LocalTime oraInizio;
	
	@NotNull(message = "inserisci una durata")
	private Long idDurata;
	
	@NotBlank(message = "inserisci delle note")
	private String note;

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

	public LocalTime getOraInizio() {
		return oraInizio;
	}

	public void setOraInizio(LocalTime oraInizio) {
		this.oraInizio = oraInizio;
	}

	public Long getIdDurata() {
		return idDurata;
	}

	public void setIdDurata(Long idDurata) {
		this.idDurata = idDurata;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public FissaAppuntamentoGenericoDto(@NotNull(message = "cliente non presente, riprova") Long idCliente,
			@NotNull(message = "data non presente, riprova") LocalDate dataAppuntamento,
			@NotNull(message = "inserisci un'ora di inizio") LocalTime oraInizio,
			@NotNull(message = "inserisci una durata") Long idDurata,
			@NotBlank(message = "inserisci delle note") String note) {
		super();
		this.idCliente = idCliente;
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizio = oraInizio;
		this.idDurata = idDurata;
		this.note = note;
	}
	
	public FissaAppuntamentoGenericoDto() {
		
	}
	
}
