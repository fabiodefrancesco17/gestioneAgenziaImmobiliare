package it.rf.gestagimm.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FissaAppuntamentoContrattoDto {

	@NotNull(message = "Seleziona un id contratto")
	private Long idContratto;
	
	@NotNull(message = "Inserisci una data di appuntamento")
	private LocalDate dataAppuntamento;
	
	@NotNull(message = "Inserisci un orario di inizio")
	private LocalTime oraInizio;
	
	@NotNull(message = "Inserisci una durata")
	private Long idDurata;
	
	@NotBlank(message = "Inserisci le note")
	private String note;

	public Long getIdContratto() {
		return idContratto;
	}

	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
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

	public FissaAppuntamentoContrattoDto(@NotNull(message = "Seleziona un id contratto") Long idContratto,
			@NotNull(message = "Inserisci una data di appuntamento") LocalDate dataAppuntamento,
			@NotNull(message = "Inserisci un orario di inizio") LocalTime oraInizio,
			@NotNull(message = "Inserisci una durata") Long idDurata,
			@NotBlank(message = "Inserisci le note") String note) {
		super();
		this.idContratto = idContratto;
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizio = oraInizio;
		this.idDurata = idDurata;
		this.note = note;
	}
	
	public FissaAppuntamentoContrattoDto() {
		// TODO Auto-generated constructor stub
	}
	
}
