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
@Table(name = "contiene")
public class Contiene {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idContiene;
	
	@Column
	private Double mqContiene;
	
	@Column
	private Boolean esternoContiene;
	
	@Column
	private Boolean legittimoContiene;
	
	@Column
	private String descrizioneContiene;
	
	@ManyToOne
	@JoinColumn(name = "idImmobile")
	private Immobile immobileContiene;
	
	@ManyToOne
	@JoinColumn(name = "idPertinenza")
	private Pertinenza pertinenzaContiene;

	public Long getIdContiene() {
		return idContiene;
	}

	public void setIdContiene(Long idContiene) {
		this.idContiene = idContiene;
	}

	public Double getMqContiene() {
		return mqContiene;
	}

	public void setMqContiene(Double mqContiene) {
		this.mqContiene = mqContiene;
	}

	public Boolean getEsternoContiene() {
		return esternoContiene;
	}

	public void setEsternoContiene(Boolean esternoContiene) {
		this.esternoContiene = esternoContiene;
	}

	public Boolean getLegittimoContiene() {
		return legittimoContiene;
	}

	public void setLegittimoContiene(Boolean legittimoContiene) {
		this.legittimoContiene = legittimoContiene;
	}

	public String getDescrizioneContiene() {
		return descrizioneContiene;
	}

	public void setDescrizioneContiene(String descrizioneContiene) {
		this.descrizioneContiene = descrizioneContiene;
	}

	public Immobile getImmobileContiene() {
		return immobileContiene;
	}

	public void setImmobileContiene(Immobile immobileContiene) {
		this.immobileContiene = immobileContiene;
	}

	public Pertinenza getPertinenzaContiene() {
		return pertinenzaContiene;
	}

	public void setPertinenzaContiene(Pertinenza pertinenzaContiene) {
		this.pertinenzaContiene = pertinenzaContiene;
	}

	public Contiene(Long idContiene, Double mqContiene, Boolean esternoContiene, Boolean legittimoContiene,
			String descrizioneContiene, Immobile immobileContiene, Pertinenza pertinenzaContiene) {
		super();
		this.idContiene = idContiene;
		this.mqContiene = mqContiene;
		this.esternoContiene = esternoContiene;
		this.legittimoContiene = legittimoContiene;
		this.descrizioneContiene = descrizioneContiene;
		this.immobileContiene = immobileContiene;
		this.pertinenzaContiene = pertinenzaContiene;
	}
	
	public Contiene() {
		
	}
}
