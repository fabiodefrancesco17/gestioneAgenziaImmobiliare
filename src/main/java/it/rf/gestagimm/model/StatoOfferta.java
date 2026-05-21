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
@Table(name = "statoOfferta")
public class StatoOfferta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idStatoOfferta;
	
	@Column
	private String nomeStatoOfferta;
	
	@Column
	private String descrizioneStatoOfferta;
	
	@OneToMany(mappedBy = "statoOffertaOfferta")
	private List<Offerta> listaOfferteStatoOfferta;

	public Long getIdStatoOfferta() {
		return idStatoOfferta;
	}

	public void setIdStatoOfferta(Long idStatoOfferta) {
		this.idStatoOfferta = idStatoOfferta;
	}

	public String getNomeStatoOfferta() {
		return nomeStatoOfferta;
	}

	public void setNomeStatoOfferta(String nomeStatoOfferta) {
		this.nomeStatoOfferta = nomeStatoOfferta;
	}

	public String getDescrizioneStatoOfferta() {
		return descrizioneStatoOfferta;
	}

	public void setDescrizioneStatoOfferta(String descrizioneStatoOfferta) {
		this.descrizioneStatoOfferta = descrizioneStatoOfferta;
	}

	public List<Offerta> getListaOfferteStatoOfferta() {
		return listaOfferteStatoOfferta;
	}

	public void setListaOfferteStatoOfferta(List<Offerta> listaOfferteStatoOfferta) {
		this.listaOfferteStatoOfferta = listaOfferteStatoOfferta;
	}

	public StatoOfferta(Long idStatoOfferta, String nomeStatoOfferta, String descrizioneStatoOfferta,
			List<Offerta> listaOfferteStatoOfferta) {
		super();
		this.idStatoOfferta = idStatoOfferta;
		this.nomeStatoOfferta = nomeStatoOfferta;
		this.descrizioneStatoOfferta = descrizioneStatoOfferta;
		this.listaOfferteStatoOfferta = listaOfferteStatoOfferta;
	}
	
	public StatoOfferta() {
		
	}
}
