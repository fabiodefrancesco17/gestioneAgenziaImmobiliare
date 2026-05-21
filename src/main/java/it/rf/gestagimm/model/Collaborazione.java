package it.rf.gestagimm.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "collaborazione")
public class Collaborazione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idCollaborazione;
	
	@Column
	private Double importoCollaborazione;
	
	@ManyToOne
	@JoinColumn(name = "idContratto")
	private Contratto contrattoCollaborazione;
	
	@ManyToOne
	@JoinColumn(name = "idOperatoreEsterno")
	private OperatoreEsterno opEsternoCollaborante;

	public Long getIdCollaborazione() {
		return idCollaborazione;
	}

	public void setIdCollaborazione(Long idCollaborazione) {
		this.idCollaborazione = idCollaborazione;
	}

	public Double getImportoCollaborazione() {
		return importoCollaborazione;
	}

	public void setImportoCollaborazione(Double importoCollaborazione) {
		this.importoCollaborazione = importoCollaborazione;
	}

	public Contratto getContrattoCollaborazione() {
		return contrattoCollaborazione;
	}

	public void setContrattoCollaborazione(Contratto contrattoCollaborazione) {
		this.contrattoCollaborazione = contrattoCollaborazione;
	}

	public OperatoreEsterno getOpEsternoCollaborante() {
		return opEsternoCollaborante;
	}

	public void setOpEsternoCollaborante(OperatoreEsterno opEsternoCollaborante) {
		this.opEsternoCollaborante = opEsternoCollaborante;
	}

	public Collaborazione(Long idCollaborazione, Double importoCollaborazione, Contratto contrattoCollaborazione,
			OperatoreEsterno opEsternoCollaborante) {
		super();
		this.idCollaborazione = idCollaborazione;
		this.importoCollaborazione = importoCollaborazione;
		this.contrattoCollaborazione = contrattoCollaborazione;
		this.opEsternoCollaborante = opEsternoCollaborante;
	}
	
	public Collaborazione() {
		
	}
	
}
