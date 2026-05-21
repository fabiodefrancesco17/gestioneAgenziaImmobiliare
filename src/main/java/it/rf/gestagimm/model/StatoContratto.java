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
@Table(name = "statoContratto")
public class StatoContratto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idStatoContratto;
	
	@Column
	private String nomeStatoContratto;
	
	@Column
	private String descrizioneStatoContratto;
	
	@OneToMany(mappedBy = "statoContrattoContratto")
	private List<Contratto> elencoContrattiStatoContratto;

	public Long getIdStatoContratto() {
		return idStatoContratto;
	}

	public void setIdStatoContratto(Long idStatoContratto) {
		this.idStatoContratto = idStatoContratto;
	}

	public String getNomeStatoContratto() {
		return nomeStatoContratto;
	}

	public void setNomeStatoContratto(String nomeStatoContratto) {
		this.nomeStatoContratto = nomeStatoContratto;
	}

	public String getDescrizioneStatoContratto() {
		return descrizioneStatoContratto;
	}

	public void setDescrizioneStatoContratto(String descrizioneStatoContratto) {
		this.descrizioneStatoContratto = descrizioneStatoContratto;
	}

	public List<Contratto> getElencoContrattiStatoContratto() {
		return elencoContrattiStatoContratto;
	}

	public void setElencoContrattiStatoContratto(List<Contratto> elencoContrattiStatoContratto) {
		this.elencoContrattiStatoContratto = elencoContrattiStatoContratto;
	}

	public StatoContratto(Long idStatoContratto, String nomeStatoContratto, String descrizioneStatoContratto,
			List<Contratto> elencoContrattiStatoContratto) {
		super();
		this.idStatoContratto = idStatoContratto;
		this.nomeStatoContratto = nomeStatoContratto;
		this.descrizioneStatoContratto = descrizioneStatoContratto;
		this.elencoContrattiStatoContratto = elencoContrattiStatoContratto;
	}
	
	public StatoContratto() {
		
	}
}
