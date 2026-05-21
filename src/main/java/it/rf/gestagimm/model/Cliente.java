package it.rf.gestagimm.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="cliente")
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idCliente;
	
	@Column(unique = true)
	private String cfCliente;
	
	@Column
	private String cognomeCliente;
	
	@Column
	private String nomeCliente;
	
	@Column(unique = true)
	private String usernameCliente;
	
	@Column
	private String passwordCliente;

	@JsonIgnore
	@OneToMany(mappedBy = "clienteContrae")
	private List<Contrae> elencoContraeCliente;
	
	public Cliente(Long idCliente, String cfCliente, String cognomeCliente, String nomeCliente, String usernameCliente,
			String passwordCliente, List<Contrae> elencoContraeCliente) {
		super();
		this.idCliente = idCliente;
		this.cfCliente = cfCliente;
		this.cognomeCliente = cognomeCliente;
		this.nomeCliente = nomeCliente;
		this.usernameCliente = usernameCliente;
		this.passwordCliente = passwordCliente;
		this.elencoContraeCliente = elencoContraeCliente;
	}



	public Long getIdCliente() {
		return idCliente;
	}



	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}



	public String getCfCliente() {
		return cfCliente;
	}



	public void setCfCliente(String cfCliente) {
		this.cfCliente = cfCliente;
	}



	public String getCognomeCliente() {
		return cognomeCliente;
	}



	public void setCognomeCliente(String cognomeCliente) {
		this.cognomeCliente = cognomeCliente;
	}



	public String getNomeCliente() {
		return nomeCliente;
	}



	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}



	public String getUsernameCliente() {
		return usernameCliente;
	}



	public void setUsernameCliente(String usernameCliente) {
		this.usernameCliente = usernameCliente;
	}



	public String getPasswordCliente() {
		return passwordCliente;
	}



	public void setPasswordCliente(String passwordCliente) {
		this.passwordCliente = passwordCliente;
	}



	public List<Contrae> getElencoContraeCliente() {
		return elencoContraeCliente;
	}



	public void setElencoContraeCliente(List<Contrae> elencoContraeCliente) {
		this.elencoContraeCliente = elencoContraeCliente;
	}



	public Cliente() {
		
	}
}
