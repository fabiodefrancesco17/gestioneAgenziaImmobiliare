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
@Table(name = "indirizzo")
public class Indirizzo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idIndirizzo;
	
	@Column
	private String via;
	
	@Column
	private Integer nCivico;
	
	@Column
	private Integer cap;
	
	@Column
	private String nomeComune;
	
	@Column
	private String nomeProvincia;
	
	@Column
	private String nomeRegione;

	@OneToMany(mappedBy = "indirizzoImmobile")
	private List<Immobile> elencoImmobiliIndirizzo;

	public Long getIdIndirizzo() {
		return idIndirizzo;
	}

	public void setIdIndirizzo(Long idIndirizzo) {
		this.idIndirizzo = idIndirizzo;
	}

	public String getVia() {
		return via;
	}

	public void setVia(String via) {
		this.via = via;
	}

	public Integer getnCivico() {
		return nCivico;
	}

	public void setnCivico(Integer nCivico) {
		this.nCivico = nCivico;
	}

	public Integer getCap() {
		return cap;
	}

	public void setCap(Integer cap) {
		this.cap = cap;
	}

	public String getNomeComune() {
		return nomeComune;
	}

	public void setNomeComune(String nomeComune) {
		this.nomeComune = nomeComune;
	}

	public String getNomeProvincia() {
		return nomeProvincia;
	}

	public void setNomeProvincia(String nomeProvincia) {
		this.nomeProvincia = nomeProvincia;
	}

	public String getNomeRegione() {
		return nomeRegione;
	}

	public void setNomeRegione(String nomeRegione) {
		this.nomeRegione = nomeRegione;
	}

	public List<Immobile> getElencoImmobiliIndirizzo() {
		return elencoImmobiliIndirizzo;
	}

	public void setElencoImmobiliIndirizzo(List<Immobile> elencoImmobiliIndirizzo) {
		this.elencoImmobiliIndirizzo = elencoImmobiliIndirizzo;
	}

	public Indirizzo(Long idIndirizzo, String via, Integer nCivico, Integer cap, String nomeComune,
			String nomeProvincia, String nomeRegione, List<Immobile> elencoImmobiliIndirizzo) {
		super();
		this.idIndirizzo = idIndirizzo;
		this.via = via;
		this.nCivico = nCivico;
		this.cap = cap;
		this.nomeComune = nomeComune;
		this.nomeProvincia = nomeProvincia;
		this.nomeRegione = nomeRegione;
		this.elencoImmobiliIndirizzo = elencoImmobiliIndirizzo;
	}
	
	public Indirizzo() {
		
	}
	
}
