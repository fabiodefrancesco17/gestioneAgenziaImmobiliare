package it.rf.gestagimm.dto;

public class OperatoreDTO {

	private Long idOperatore;
	
	private String cfOperatore;
	
	private String cognomeOperatore;
	
	private String nomeOperatore;
	
	private String usernameOperatore;
	
	private String passwordOperatore;
	
	private Long idCategoriaOperatore;

	private String nomeCategoriaOperatore;
	
	public OperatoreDTO(Long idOperatore, String nomeOperatore, String cognomeOperatore, String cfOperatore,
			String usernameOperatore, String passwordOperatore, Long idCategoriaOperatore,
			String nomeCategoriaOperatore) {
		super();
		this.idOperatore = idOperatore;
		this.nomeOperatore = nomeOperatore;
		this.cognomeOperatore = cognomeOperatore;
		this.cfOperatore = cfOperatore;
		this.usernameOperatore = usernameOperatore;
		this.passwordOperatore = passwordOperatore;
		this.idCategoriaOperatore = idCategoriaOperatore;
		this.nomeCategoriaOperatore = nomeCategoriaOperatore;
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

	public String getUsernameOperatore() {
		return usernameOperatore;
	}

	public void setUsernameOperatore(String usernameOperatore) {
		this.usernameOperatore = usernameOperatore;
	}

	public String getPasswordOperatore() {
		return passwordOperatore;
	}

	public void setPasswordOperatore(String passwordOperatore) {
		this.passwordOperatore = passwordOperatore;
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

	public OperatoreDTO() {
		
	}
	
}
