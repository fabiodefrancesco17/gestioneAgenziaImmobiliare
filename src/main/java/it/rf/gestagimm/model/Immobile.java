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
@Table(name = "immobile")
public class Immobile {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idImmobile;
	
	@Column
	private String descrizioneImmobile;
	
	@Column
	private Integer foglioImmobile;
	
	@Column
	private Integer particellaImmobile;
	
	@Column
	private Integer subalternoImmobile;
	
	@Column
	private Integer nVaniImmobile;
	
	@Column
	private Integer nBagniImmobile;
	
	@Column
	private Integer pianoImmobile;
	
	@Column
	private Double mqImmobile;
	
	@Column
	private Boolean occupato;
	
	@Column
	private Double valImmobile;
	
	@OneToMany(mappedBy = "immobileContratto")
	private List<Contratto> elencoContrattiImmobile;
	
	@ManyToOne
	@JoinColumn(name = "idDestinazioneUso")
	private DestinazioneUso destinazioneUsoImmobile;
	
	@OneToMany(mappedBy = "immobileContiene")
	private List<Contiene> elencoContieneImmobile;
	
	@ManyToOne
	@JoinColumn(name = "idIndirizzo")
	private Indirizzo indirizzoImmobile;
	
	public Immobile(Long idImmobile, String descrizioneImmobile, Integer foglioImmobile, Integer particellaImmobile,
			Integer subalternoImmobile, Integer nVaniImmobile, Integer nBagniImmobile, Integer pianoImmobile,
			Double mqImmobile, Boolean occupato, Double valImmobile, List<Contratto> elencoContrattiImmobile,
			DestinazioneUso destinazioneUsoImmobile, List<Contiene> elencoContieneImmobile,
			Indirizzo indirizzoImmobile) {
		super();
		this.idImmobile = idImmobile;
		this.descrizioneImmobile = descrizioneImmobile;
		this.foglioImmobile = foglioImmobile;
		this.particellaImmobile = particellaImmobile;
		this.subalternoImmobile = subalternoImmobile;
		this.nVaniImmobile = nVaniImmobile;
		this.nBagniImmobile = nBagniImmobile;
		this.pianoImmobile = pianoImmobile;
		this.mqImmobile = mqImmobile;
		this.occupato = occupato;
		this.valImmobile = valImmobile;
		this.elencoContrattiImmobile = elencoContrattiImmobile;
		this.destinazioneUsoImmobile = destinazioneUsoImmobile;
		this.elencoContieneImmobile = elencoContieneImmobile;
		this.indirizzoImmobile = indirizzoImmobile;
	}

	public Long getIdImmobile() {
		return idImmobile;
	}

	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
	}

	public String getDescrizioneImmobile() {
		return descrizioneImmobile;
	}

	public void setDescrizioneImmobile(String descrizioneImmobile) {
		this.descrizioneImmobile = descrizioneImmobile;
	}

	public Integer getFoglioImmobile() {
		return foglioImmobile;
	}

	public void setFoglioImmobile(Integer foglioImmobile) {
		this.foglioImmobile = foglioImmobile;
	}

	public Integer getParticellaImmobile() {
		return particellaImmobile;
	}

	public void setParticellaImmobile(Integer particellaImmobile) {
		this.particellaImmobile = particellaImmobile;
	}

	public Integer getSubalternoImmobile() {
		return subalternoImmobile;
	}

	public void setSubalternoImmobile(Integer subalternoImmobile) {
		this.subalternoImmobile = subalternoImmobile;
	}

	public Integer getnVaniImmobile() {
		return nVaniImmobile;
	}

	public void setnVaniImmobile(Integer nVaniImmobile) {
		this.nVaniImmobile = nVaniImmobile;
	}

	public Integer getnBagniImmobile() {
		return nBagniImmobile;
	}

	public void setnBagniImmobile(Integer nBagniImmobile) {
		this.nBagniImmobile = nBagniImmobile;
	}

	public Integer getPianoImmobile() {
		return pianoImmobile;
	}

	public void setPianoImmobile(Integer pianoImmobile) {
		this.pianoImmobile = pianoImmobile;
	}

	public Double getMqImmobile() {
		return mqImmobile;
	}

	public void setMqImmobile(Double mqImmobile) {
		this.mqImmobile = mqImmobile;
	}

	public Boolean getOccupato() {
		return occupato;
	}

	public void setOccupato(Boolean occupato) {
		this.occupato = occupato;
	}

	public Double getValImmobile() {
		return valImmobile;
	}

	public void setValImmobile(Double valImmobile) {
		this.valImmobile = valImmobile;
	}

	public List<Contratto> getElencoContrattiImmobile() {
		return elencoContrattiImmobile;
	}

	public void setElencoContrattiImmobile(List<Contratto> elencoContrattiImmobile) {
		this.elencoContrattiImmobile = elencoContrattiImmobile;
	}

	public DestinazioneUso getDestinazioneUsoImmobile() {
		return destinazioneUsoImmobile;
	}

	public void setDestinazioneUsoImmobile(DestinazioneUso destinazioneUsoImmobile) {
		this.destinazioneUsoImmobile = destinazioneUsoImmobile;
	}

	public List<Contiene> getElencoContieneImmobile() {
		return elencoContieneImmobile;
	}

	public void setElencoContieneImmobile(List<Contiene> elencoContieneImmobile) {
		this.elencoContieneImmobile = elencoContieneImmobile;
	}

	public Indirizzo getIndirizzoImmobile() {
		return indirizzoImmobile;
	}

	public void setIndirizzoImmobile(Indirizzo indirizzoImmobile) {
		this.indirizzoImmobile = indirizzoImmobile;
	}

	public Immobile() {
		
	}
}
