package it.rf.gestagimm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InserimentoOperatoreDTO {

	@NotBlank(message = "Inserisci il nome")
	private String nomeOperatore;
	
	@NotBlank(message = "Inserisci il cognome")
	private String cognomeOperatore;
	
	@NotBlank(message = "Inserisci il cf")
	private String cfOperatore;
	
	@NotBlank(message = "Inserisci l'username")
	private String usernameOperatore;
	
	@NotBlank(message = "Inserisci la password")
	private String passwordOperatore;
	
	@NotNull(message = "Inserisci la categoria")
	private Long idCategoriaOperatore;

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

	public InserimentoOperatoreDTO(@NotBlank(message = "Inserisci il nome") String nomeOperatore,
			@NotBlank(message = "Inserisci il cognome") String cognomeOperatore,
			@NotBlank(message = "Inserisci il cf") String cfOperatore,
			@NotBlank(message = "Inserisci l'username") String usernameOperatore,
			@NotBlank(message = "Inserisci la password") String passwordOperatore,
			@NotNull(message = "Inserisci la categoria") Long idCategoriaOperatore) {
		super();
		this.nomeOperatore = nomeOperatore;
		this.cognomeOperatore = cognomeOperatore;
		this.cfOperatore = cfOperatore;
		this.usernameOperatore = usernameOperatore;
		this.passwordOperatore = passwordOperatore;
		this.idCategoriaOperatore = idCategoriaOperatore;
	}
	
	public InserimentoOperatoreDTO() {
		
	}
	
}
