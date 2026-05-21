package it.rf.gestagimm.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "offerta")
public class Offerta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idOfferta;
	
	@Column
	private LocalDate dataOfferta;
	
	@Column
	private Double importoOfferta;
	
	@ManyToOne
	@JoinColumn(name = "idContratto")
	private Contratto contrattoOfferta;
	
	@ManyToOne
	@JoinColumn(name = "idStatoOfferta")
	private StatoOfferta statoOffertaOfferta;
	
	public Offerta(Long idOfferta, LocalDate dataOfferta, Double importoOfferta, Contratto contrattoOfferta,
			StatoOfferta statoOffertaOfferta) {
		super();
		this.idOfferta = idOfferta;
		this.dataOfferta = dataOfferta;
		this.importoOfferta = importoOfferta;
		this.contrattoOfferta = contrattoOfferta;
		this.statoOffertaOfferta = statoOffertaOfferta;
	}

	public Long getIdOfferta() {
		return idOfferta;
	}

	public void setIdOfferta(Long idOfferta) {
		this.idOfferta = idOfferta;
	}

	public LocalDate getDataOfferta() {
		return dataOfferta;
	}

	public void setDataOfferta(LocalDate dataOfferta) {
		this.dataOfferta = dataOfferta;
	}

	public Double getImportoOfferta() {
		return importoOfferta;
	}

	public void setImportoOfferta(Double importoOfferta) {
		this.importoOfferta = importoOfferta;
	}

	public Contratto getContrattoOfferta() {
		return contrattoOfferta;
	}

	public void setContrattoOfferta(Contratto contrattoOfferta) {
		this.contrattoOfferta = contrattoOfferta;
	}

	public StatoOfferta getStatoOffertaOfferta() {
		return statoOffertaOfferta;
	}

	public void setStatoOffertaOfferta(StatoOfferta statoOffertaOfferta) {
		this.statoOffertaOfferta = statoOffertaOfferta;
	}

	public Offerta() {
		
	}
}
