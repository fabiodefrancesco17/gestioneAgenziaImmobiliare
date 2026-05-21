package it.rf.gestagimm.model;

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
@Table(name = "gestito")
public class Gestito {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idGestito;
	
	@Column
	private Boolean pressoImmobileGestito;
	
	@ManyToOne
	@JoinColumn(name = "idOperatore")
	private Operatore operatoreGestito;
	
	@ManyToOne
	@JoinColumn(name = "idAppuntamento")
	private Appuntamento appuntamentoGestito;
	
	@ManyToOne
	@JoinColumn(name = "idContratto")
	private Contratto contrattoGestito;
	
	
	
	public Gestito(Long idGestito, Boolean pressoImmobileGestito, Operatore operatoreGestito,
			Appuntamento appuntamentoGestito, Contratto contrattoGestito) {
		super();
		this.idGestito = idGestito;
		this.pressoImmobileGestito = pressoImmobileGestito;
		this.operatoreGestito = operatoreGestito;
		this.appuntamentoGestito = appuntamentoGestito;
		this.contrattoGestito = contrattoGestito;
	}



	public Long getIdGestito() {
		return idGestito;
	}



	public void setIdGestito(Long idGestito) {
		this.idGestito = idGestito;
	}



	public Boolean getPressoImmobileGestito() {
		return pressoImmobileGestito;
	}



	public void setPressoImmobileGestito(Boolean pressoImmobileGestito) {
		this.pressoImmobileGestito = pressoImmobileGestito;
	}



	public Operatore getOperatoreGestito() {
		return operatoreGestito;
	}



	public void setOperatoreGestito(Operatore operatoreGestito) {
		this.operatoreGestito = operatoreGestito;
	}



	public Appuntamento getAppuntamentoGestito() {
		return appuntamentoGestito;
	}



	public void setAppuntamentoGestito(Appuntamento appuntamentoGestito) {
		this.appuntamentoGestito = appuntamentoGestito;
	}



	public Contratto getContrattoGestito() {
		return contrattoGestito;
	}



	public void setContrattoGestito(Contratto contrattoGestito) {
		this.contrattoGestito = contrattoGestito;
	}



	public Gestito() {
		
	}
	
}
