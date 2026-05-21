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
@Table(name = "operatoreEsterno")
public class OperatoreEsterno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idOperatoreEsterno;
	
	@Column
	private String nomeOperatoreEsterno;
	
	@Column
	private String cognomeOperatoreEsterno;

	@Column(unique = true)
	private String cfOperatoreEsterno;
	
	@Column
	private Long cellulareOperatoreEsterno;
	
	@OneToMany(mappedBy = "opEsternoCollaborante")
	private List<Collaborazione> elencoCollaborazioneOpeEst;

	public Long getIdOperatoreEsterno() {
		return idOperatoreEsterno;
	}

	public void setIdOperatoreEsterno(Long idOperatoreEsterno) {
		this.idOperatoreEsterno = idOperatoreEsterno;
	}

	public String getNomeOperatoreEsterno() {
		return nomeOperatoreEsterno;
	}

	public void setNomeOperatoreEsterno(String nomeOperatoreEsterno) {
		this.nomeOperatoreEsterno = nomeOperatoreEsterno;
	}

	public String getCognomeOperatoreEsterno() {
		return cognomeOperatoreEsterno;
	}

	public void setCognomeOperatoreEsterno(String cognomeOperatoreEsterno) {
		this.cognomeOperatoreEsterno = cognomeOperatoreEsterno;
	}

	public String getCfOperatoreEsterno() {
		return cfOperatoreEsterno;
	}

	public void setCfOperatoreEsterno(String cfOperatoreEsterno) {
		this.cfOperatoreEsterno = cfOperatoreEsterno;
	}

	public Long getCellulareOperatoreEsterno() {
		return cellulareOperatoreEsterno;
	}

	public void setCellulareOperatoreEsterno(Long cellulareOperatoreEsterno) {
		this.cellulareOperatoreEsterno = cellulareOperatoreEsterno;
	}

	public List<Collaborazione> getElencoCollaborazioneOpeEst() {
		return elencoCollaborazioneOpeEst;
	}

	public void setElencoCollaborazioneOpeEst(List<Collaborazione> elencoCollaborazioneOpeEst) {
		this.elencoCollaborazioneOpeEst = elencoCollaborazioneOpeEst;
	}

	public OperatoreEsterno(Long idOperatoreEsterno, String nomeOperatoreEsterno, String cognomeOperatoreEsterno,
			String cfOperatoreEsterno, Long cellulareOperatoreEsterno,
			List<Collaborazione> elencoCollaborazioneOpeEst) {
		super();
		this.idOperatoreEsterno = idOperatoreEsterno;
		this.nomeOperatoreEsterno = nomeOperatoreEsterno;
		this.cognomeOperatoreEsterno = cognomeOperatoreEsterno;
		this.cfOperatoreEsterno = cfOperatoreEsterno;
		this.cellulareOperatoreEsterno = cellulareOperatoreEsterno;
		this.elencoCollaborazioneOpeEst = elencoCollaborazioneOpeEst;
	}
	
	public OperatoreEsterno() {
		
	}
}
