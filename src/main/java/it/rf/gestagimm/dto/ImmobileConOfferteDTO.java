package it.rf.gestagimm.dto;

public class ImmobileConOfferteDTO {

	private Long idImmobile;
	private String descrizione;
	private Double mq;
	private Integer vani;
	private Integer bagni;
	private Double valore;
	private String via;
	private Integer civico;
	private String comune;
	private Long idCliente;
	private Long numeroOfferte;
	
	public ImmobileConOfferteDTO(Long idImmobile, String descrizione, Double mq, Integer vani, Integer bagni,
			Double valore, String via, Integer civico, String comune, Long idCliente, Long numeroOfferte) {
		super();
		this.idImmobile = idImmobile;
		this.descrizione = descrizione;
		this.mq = mq;
		this.vani = vani;
		this.bagni = bagni;
		this.valore = valore;
		this.via = via;
		this.civico = civico;
		this.comune = comune;
		this.idCliente = idCliente;
		this.numeroOfferte = numeroOfferte;
	}

	public Long getIdImmobile() {
		return idImmobile;
	}

	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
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

	public Integer getVani() {
		return vani;
	}

	public void setVani(Integer vani) {
		this.vani = vani;
	}

	public Integer getBagni() {
		return bagni;
	}

	public void setBagni(Integer bagni) {
		this.bagni = bagni;
	}

	public Double getValore() {
		return valore;
	}

	public void setValore(Double valore) {
		this.valore = valore;
	}

	public String getVia() {
		return via;
	}

	public void setVia(String via) {
		this.via = via;
	}

	public Integer getCivico() {
		return civico;
	}

	public void setCivico(Integer civico) {
		this.civico = civico;
	}

	public String getComune() {
		return comune;
	}

	public void setComune(String comune) {
		this.comune = comune;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public Long getNumeroOfferte() {
		return numeroOfferte;
	}

	public void setNumeroOfferte(Long numeroOfferte) {
		this.numeroOfferte = numeroOfferte;
	}

	public ImmobileConOfferteDTO() {
		
	}
	
}
