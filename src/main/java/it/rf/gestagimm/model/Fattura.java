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
@Table(name = "fattura")
public class Fattura {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idFattura;
	
	@Column
	private Double importoFattura;
	
	@Column
	private Boolean saldatoFattura;
	
	@Column
	private LocalDate dataSaldoFattura;
	
	@ManyToOne
	@JoinColumn(name = "idContratto")
	private Contratto contrattoFattura;
	
	public Fattura(Long idFattura, Double importoFattura, Boolean saldatoFattura, LocalDate dataSaldoFattura,
			Contratto contrattoFattura) {
		super();
		this.idFattura = idFattura;
		this.importoFattura = importoFattura;
		this.saldatoFattura = saldatoFattura;
		this.dataSaldoFattura = dataSaldoFattura;
		this.contrattoFattura = contrattoFattura;
	}

	public Long getIdFattura() {
		return idFattura;
	}

	public void setIdFattura(Long idFattura) {
		this.idFattura = idFattura;
	}

	public Double getImportoFattura() {
		return importoFattura;
	}

	public void setImportoFattura(Double importoFattura) {
		this.importoFattura = importoFattura;
	}

	public Boolean getSaldatoFattura() {
		return saldatoFattura;
	}

	public void setSaldatoFattura(Boolean saldatoFattura) {
		this.saldatoFattura = saldatoFattura;
	}

	public LocalDate getDataSaldoFattura() {
		return dataSaldoFattura;
	}

	public void setDataSaldoFattura(LocalDate dataSaldoFattura) {
		this.dataSaldoFattura = dataSaldoFattura;
	}

	public Contratto getContrattoFattura() {
		return contrattoFattura;
	}

	public void setContrattoFattura(Contratto contrattoFattura) {
		this.contrattoFattura = contrattoFattura;
	}

	public Fattura() {
		
	}
	
}
