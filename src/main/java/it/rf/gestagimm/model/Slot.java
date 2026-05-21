package it.rf.gestagimm.model;

import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "slot")
public class Slot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idSlot;
	
	@Column
	private Integer durataSlot;
	
	@OneToMany(mappedBy = "slotAppuntamento")
	private List<Appuntamento> elencoAppuntamentoSlot;
	
	public Slot(Long idSlot, Integer durataSlot, List<Appuntamento> elencoAppuntamentoSlot) {
		super();
		this.idSlot = idSlot;
		this.durataSlot = durataSlot;
		this.elencoAppuntamentoSlot = elencoAppuntamentoSlot;
	}

	public Long getIdSlot() {
		return idSlot;
	}

	public void setIdSlot(Long idSlot) {
		this.idSlot = idSlot;
	}

	public Integer getDurataSlot() {
		return durataSlot;
	}

	public void setDurataSlot(Integer durataSlot) {
		this.durataSlot = durataSlot;
	}

	public List<Appuntamento> getElencoAppuntamentoSlot() {
		return elencoAppuntamentoSlot;
	}

	public void setElencoAppuntamentoSlot(List<Appuntamento> elencoAppuntamentoSlot) {
		this.elencoAppuntamentoSlot = elencoAppuntamentoSlot;
	}

	public Slot() {
		
	}
}
