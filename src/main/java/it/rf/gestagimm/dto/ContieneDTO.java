package it.rf.gestagimm.dto;

public class ContieneDTO {

	private String nome;
	private String descrizione;
	private Double mq;
	private Boolean esterno;
	private Boolean legittimo;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public Double getMq() {
		return mq;
	}
	public void setMq(Double mq) {
		this.mq = mq;
	}
	public Boolean getEsterno() {
		return esterno;
	}
	public void setEsterno(Boolean esterno) {
		this.esterno = esterno;
	}
	public Boolean getLegittimo() {
		return legittimo;
	}
	public void setLegittimo(Boolean legittimo) {
		this.legittimo = legittimo;
	}
	
	public ContieneDTO(String nome, String descrizione, Double mq, Boolean esterno, Boolean legittimo) {
		super();
		this.nome = nome;
		this.descrizione = descrizione;
		this.mq = mq;
		this.esterno = esterno;
		this.legittimo = legittimo;
	}
	
	public ContieneDTO() {
		
	}
	
}
