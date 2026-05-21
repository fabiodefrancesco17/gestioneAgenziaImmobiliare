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
@Table(name="operatore")
public class Operatore {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long idOperatore;
	
	@Column
	private String nomeOperatore;
	
	@Column
	private String cognomeOperatore;
	
	@Column(unique = true)
	private String cfOperatore;
	
	@Column(unique = true)
	private String userOperatore;
	
	@Column
	private String passwordOperatore;
	
	@ManyToOne
	@JoinColumn(name = "idCategoriaOperatore")
	private CategoriaOperatore categoriaOperatore;
	
	@OneToMany(mappedBy = "operatoreGestito")
	private List<Gestito> elencoGestioniOperatore;

	
	
	public Operatore(Long idOperatore, String nomeOperatore, String cognomeOperatore, String cfOperatore,
			String userOperatore, String passwordOperatore, CategoriaOperatore categoriaOperatore,
			List<Gestito> elencoGestioniOperatore) {
		super();
		this.idOperatore = idOperatore;
		this.nomeOperatore = nomeOperatore;
		this.cognomeOperatore = cognomeOperatore;
		this.cfOperatore = cfOperatore;
		this.userOperatore = userOperatore;
		this.passwordOperatore = passwordOperatore;
		this.categoriaOperatore = categoriaOperatore;
		this.elencoGestioniOperatore = elencoGestioniOperatore;
	}



	public Long getIdOperatore() {
		return idOperatore;
	}



	public void setIdOperatore(Long idOperatore) {
		this.idOperatore = idOperatore;
	}



	public String getNomeOperatore() {
		return nomeOperatore;
	}



	public void setNomeOperatore(String nomeOperatore) {
		this.nomeOperatore = nomeOperatore;
	}



	public String getCognomeOperatore() {
		return cognomeOperatore;
	}



	public void setCognomeOperatore(String cognomeOperatore) {
		this.cognomeOperatore = cognomeOperatore;
	}



	public String getCfOperatore() {
		return cfOperatore;
	}



	public void setCfOperatore(String cfOperatore) {
		this.cfOperatore = cfOperatore;
	}



	public String getUserOperatore() {
		return userOperatore;
	}



	public void setUserOperatore(String userOperatore) {
		this.userOperatore = userOperatore;
	}



	public String getPasswordOperatore() {
		return passwordOperatore;
	}



	public void setPasswordOperatore(String passwordOperatore) {
		this.passwordOperatore = passwordOperatore;
	}



	public CategoriaOperatore getCategoriaOperatore() {
		return categoriaOperatore;
	}



	public void setCategoriaOperatore(CategoriaOperatore categoriaOperatore) {
		this.categoriaOperatore = categoriaOperatore;
	}



	public List<Gestito> getElencoGestioniOperatore() {
		return elencoGestioniOperatore;
	}



	public void setElencoGestioniOperatore(List<Gestito> elencoGestioniOperatore) {
		this.elencoGestioniOperatore = elencoGestioniOperatore;
	}



	public Operatore() {
		
	}
	
}
