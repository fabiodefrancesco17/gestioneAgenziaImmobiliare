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
@Table(name = "contrae")
public class Contrae {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idContrae;
	
	@ManyToOne
	@JoinColumn(name = "idContratto")
	private Contratto contrattoContrae;
	
	@ManyToOne
	@JoinColumn(name="idCliente")
	private Cliente clienteContrae;

	public Long getIdContrae() {
		return idContrae;
	}

	public void setIdContrae(Long idContrae) {
		this.idContrae = idContrae;
	}

	public Contratto getContrattoContrae() {
		return contrattoContrae;
	}

	public void setContrattoContrae(Contratto contrattoContrae) {
		this.contrattoContrae = contrattoContrae;
	}

	public Cliente getClienteContrae() {
		return clienteContrae;
	}

	public void setClienteContrae(Cliente clienteContrae) {
		this.clienteContrae = clienteContrae;
	}

	public Contrae(Long idContrae, Contratto contrattoContrae, Cliente clienteContrae) {
		super();
		this.idContrae = idContrae;
		this.contrattoContrae = contrattoContrae;
		this.clienteContrae = clienteContrae;
	}
	
	public Contrae() {
		
	}
	
}
