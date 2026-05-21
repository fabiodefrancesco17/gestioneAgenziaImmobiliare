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
@Table(name="categoriaOperatore")
public class CategoriaOperatore {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idCategoriaOperatore;
	
	@Column
	private String nomeCategoriaOperatore;
	
	@Column
	private String descrizioneCategoriaOperatore;

	@OneToMany(mappedBy = "categoriaOperatore")
	private List<Operatore> elencoOperatoriCategoria;

	public CategoriaOperatore() {
		
	}
	
	public CategoriaOperatore(Long idCategoriaOperatore, String nomeCategoriaOperatore,
			String descrizioneCategoriaOperatore, List<Operatore> elencoOperatoriCategoria) {
		super();
		this.idCategoriaOperatore = idCategoriaOperatore;
		this.nomeCategoriaOperatore = nomeCategoriaOperatore;
		this.descrizioneCategoriaOperatore = descrizioneCategoriaOperatore;
		this.elencoOperatoriCategoria = elencoOperatoriCategoria;
	}

	public Long getIdCategoriaOperatore() {
		return idCategoriaOperatore;
	}

	public void setIdCategoriaOperatore(Long idCategoriaOperatore) {
		this.idCategoriaOperatore = idCategoriaOperatore;
	}

	public String getNomeCategoriaOperatore() {
		return nomeCategoriaOperatore;
	}

	public void setNomeCategoriaOperatore(String nomeCategoriaOperatore) {
		this.nomeCategoriaOperatore = nomeCategoriaOperatore;
	}

	public String getDescrizioneCategoriaOperatore() {
		return descrizioneCategoriaOperatore;
	}

	public void setDescrizioneCategoriaOperatore(String descrizioneCategoriaOperatore) {
		this.descrizioneCategoriaOperatore = descrizioneCategoriaOperatore;
	}

	public List<Operatore> getElencoOperatoriCategoria() {
		return elencoOperatoriCategoria;
	}

	public void setElencoOperatoriCategoria(List<Operatore> elencoOperatoriCategoria) {
		this.elencoOperatoriCategoria = elencoOperatoriCategoria;
	}
}
