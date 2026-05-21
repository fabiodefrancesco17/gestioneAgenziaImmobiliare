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
@Table(name="destinazioneUso")
public class DestinazioneUso {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idDestinazioneUso;
	
	@Column
	private String nomeDestinazioneUso;
	
	@OneToMany(mappedBy = "destinazioneUsoImmobile")
	private List<Immobile> elencoImmobileDestinazioneSpecifica;

	public Long getIdDestinazioneUso() {
		return idDestinazioneUso;
	}

	public void setIdDestinazioneUso(Long idDestinazioneUso) {
		this.idDestinazioneUso = idDestinazioneUso;
	}

	public String getNomeDestinazioneUso() {
		return nomeDestinazioneUso;
	}

	public void setNomeDestinazioneUso(String nomeDestinazioneUso) {
		this.nomeDestinazioneUso = nomeDestinazioneUso;
	}

	public List<Immobile> getElencoImmobileDestinazioneSpecifica() {
		return elencoImmobileDestinazioneSpecifica;
	}

	public void setElencoImmobileDestinazioneSpecifica(List<Immobile> elencoImmobileDestinazioneSpecifica) {
		this.elencoImmobileDestinazioneSpecifica = elencoImmobileDestinazioneSpecifica;
	}

	public DestinazioneUso(Long idDestinazioneUso, String nomeDestinazioneUso,
			List<Immobile> elencoImmobileDestinazioneSpecifica) {
		super();
		this.idDestinazioneUso = idDestinazioneUso;
		this.nomeDestinazioneUso = nomeDestinazioneUso;
		this.elencoImmobileDestinazioneSpecifica = elencoImmobileDestinazioneSpecifica;
	}
	
	public DestinazioneUso() {
		
	}
	
}
