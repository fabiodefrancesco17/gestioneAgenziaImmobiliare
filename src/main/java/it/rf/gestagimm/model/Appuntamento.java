package it.rf.gestagimm.model;

import java.time.LocalDate;
import java.time.LocalTime;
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
@Table(name="appuntamento")
public class Appuntamento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idAppuntamento;
	
	@Column
	private LocalDate dataAppuntamento; 
	
	@Column
	private LocalTime oraInizioAppuntamento;
	
	@Column
	private LocalTime oraFineAppuntamento;
	
	@Column
	private String noteAppuntamento;
	
	@OneToMany(mappedBy = "appuntamentoGestito")
	private List<Gestito> elencoGestioniAppuntamento;

	@ManyToOne
	@JoinColumn(name = "idStatoAppuntamento")
	private StatoAppuntamento elencoStatiAppuntamento;

	@ManyToOne
	@JoinColumn(name = "idSlot")
	private Slot slotAppuntamento;
	
	public Appuntamento(Long idAppuntamento, LocalDate dataAppuntamento, LocalTime oraInizioAppuntamento,
			LocalTime oraFineAppuntamento, String noteAppuntamento, List<Gestito> elencoGestioniAppuntamento,
			StatoAppuntamento elencoStatiAppuntamento, Slot slotAppuntamento) {
		super();
		this.idAppuntamento = idAppuntamento;
		this.dataAppuntamento = dataAppuntamento;
		this.oraInizioAppuntamento = oraInizioAppuntamento;
		this.oraFineAppuntamento = oraFineAppuntamento;
		this.noteAppuntamento = noteAppuntamento;
		this.elencoGestioniAppuntamento = elencoGestioniAppuntamento;
		this.elencoStatiAppuntamento = elencoStatiAppuntamento;
		this.slotAppuntamento = slotAppuntamento;
	}

	public Long getIdAppuntamento() {
		return idAppuntamento;
	}

	public void setIdAppuntamento(Long idAppuntamento) {
		this.idAppuntamento = idAppuntamento;
	}

	public LocalDate getDataAppuntamento() {
		return dataAppuntamento;
	}

	public void setDataAppuntamento(LocalDate dataAppuntamento) {
		this.dataAppuntamento = dataAppuntamento;
	}

	public LocalTime getOraInizioAppuntamento() {
		return oraInizioAppuntamento;
	}

	public void setOraInizioAppuntamento(LocalTime oraInizioAppuntamento) {
		this.oraInizioAppuntamento = oraInizioAppuntamento;
	}

	public LocalTime getOraFineAppuntamento() {
		return oraFineAppuntamento;
	}

	public void setOraFineAppuntamento(LocalTime oraFineAppuntamento) {
		this.oraFineAppuntamento = oraFineAppuntamento;
	}

	public String getNoteAppuntamento() {
		return noteAppuntamento;
	}

	public void setNoteAppuntamento(String noteAppuntamento) {
		this.noteAppuntamento = noteAppuntamento;
	}

	public List<Gestito> getElencoGestioniAppuntamento() {
		return elencoGestioniAppuntamento;
	}

	public void setElencoGestioniAppuntamento(List<Gestito> elencoGestioniAppuntamento) {
		this.elencoGestioniAppuntamento = elencoGestioniAppuntamento;
	}

	public StatoAppuntamento getElencoStatiAppuntamento() {
		return elencoStatiAppuntamento;
	}

	public void setElencoStatiAppuntamento(StatoAppuntamento elencoStatiAppuntamento) {
		this.elencoStatiAppuntamento = elencoStatiAppuntamento;
	}

	public Slot getSlotAppuntamento() {
		return slotAppuntamento;
	}

	public void setSlotAppuntamento(Slot slotAppuntamento) {
		this.slotAppuntamento = slotAppuntamento;
	}

	public Appuntamento() {
		
	}
	
}
