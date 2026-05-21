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
@Table(name = "format")
public class Format {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idFormat;
	
	@Column
	private String nome;
	
	@OneToMany(mappedBy = "formatContratto")
	private List<TipoContratto> elencoTipoContrattoFormat;

	public Long getIdFormat() {
		return idFormat;
	}

	public void setIdFormat(Long idFormat) {
		this.idFormat = idFormat;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<TipoContratto> getElencoTipoContrattoFormat() {
		return elencoTipoContrattoFormat;
	}

	public void setElencoTipoContrattoFormat(List<TipoContratto> elencoTipoContrattoFormat) {
		this.elencoTipoContrattoFormat = elencoTipoContrattoFormat;
	}

	public Format(Long idFormat, String nome, List<TipoContratto> elencoTipoContrattoFormat) {
		super();
		this.idFormat = idFormat;
		this.nome = nome;
		this.elencoTipoContrattoFormat = elencoTipoContrattoFormat;
	}
	
	public Format() {
		
	}
}
