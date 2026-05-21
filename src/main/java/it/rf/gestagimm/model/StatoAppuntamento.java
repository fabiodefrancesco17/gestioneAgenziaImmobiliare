package it.rf.gestagimm.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "statoAppuntamento")
public class StatoAppuntamento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idStatoAppuntamento;
	
	@Column
	private String nomeStatoAppuntamento;
	
	@OneToMany(mappedBy = "elencoStatiAppuntamento")
	private List<Appuntamento> appuntamentoStatoAppuntamento;
	
	public StatoAppuntamento(Long idStatoAppuntamento, String nomeStatoAppuntamento,
			List<Appuntamento> appuntamentoStatoAppuntamento) {
		super();
		this.idStatoAppuntamento = idStatoAppuntamento;
		this.nomeStatoAppuntamento = nomeStatoAppuntamento;
		this.appuntamentoStatoAppuntamento = appuntamentoStatoAppuntamento;
	}

	public Long getIdStatoAppuntamento() {
		return idStatoAppuntamento;
	}

	public void setIdStatoAppuntamento(Long idStatoAppuntamento) {
		this.idStatoAppuntamento = idStatoAppuntamento;
	}

	public String getNomeStatoAppuntamento() {
		return nomeStatoAppuntamento;
	}

	public void setNomeStatoAppuntamento(String nomeStatoAppuntamento) {
		this.nomeStatoAppuntamento = nomeStatoAppuntamento;
	}

	public List<Appuntamento> getAppuntamentoStatoAppuntamento() {
		return appuntamentoStatoAppuntamento;
	}

	public void setAppuntamentoStatoAppuntamento(List<Appuntamento> appuntamentoStatoAppuntamento) {
		this.appuntamentoStatoAppuntamento = appuntamentoStatoAppuntamento;
	}

	public StatoAppuntamento() {
		
	}
	
}
