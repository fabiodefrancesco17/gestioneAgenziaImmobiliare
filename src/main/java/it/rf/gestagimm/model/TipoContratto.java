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
@Table(name="tipoContratto")
public class TipoContratto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idTipoContratto;
	
	@Column
	private String nomeTipoContratto;
	
	@Column
	private String descrizioneTipoContratto;
	
	@OneToMany(mappedBy = "tipoContrattoC")
	private List<Contratto> elencoTipoContratto;
	
	@ManyToOne
	@JoinColumn(name = "idFormat")
	private Format formatContratto;
	
	public TipoContratto(Long idTipoContratto, String nomeTipoContratto, String descrizioneTipoContratto,
			List<Contratto> elencoTipoContratto, Format formatContratto) {
		super();
		this.idTipoContratto = idTipoContratto;
		this.nomeTipoContratto = nomeTipoContratto;
		this.descrizioneTipoContratto = descrizioneTipoContratto;
		this.elencoTipoContratto = elencoTipoContratto;
		this.formatContratto = formatContratto;
	}

	public Long getIdTipoContratto() {
		return idTipoContratto;
	}

	public void setIdTipoContratto(Long idTipoContratto) {
		this.idTipoContratto = idTipoContratto;
	}

	public String getNomeTipoContratto() {
		return nomeTipoContratto;
	}

	public void setNomeTipoContratto(String nomeTipoContratto) {
		this.nomeTipoContratto = nomeTipoContratto;
	}

	public String getDescrizioneTipoContratto() {
		return descrizioneTipoContratto;
	}

	public void setDescrizioneTipoContratto(String descrizioneTipoContratto) {
		this.descrizioneTipoContratto = descrizioneTipoContratto;
	}

	public List<Contratto> getElencoTipoContratto() {
		return elencoTipoContratto;
	}

	public void setElencoTipoContratto(List<Contratto> elencoTipoContratto) {
		this.elencoTipoContratto = elencoTipoContratto;
	}

	public Format getFormatContratto() {
		return formatContratto;
	}

	public void setFormatContratto(Format formatContratto) {
		this.formatContratto = formatContratto;
	}

	public TipoContratto() {
		
	}
	
}
