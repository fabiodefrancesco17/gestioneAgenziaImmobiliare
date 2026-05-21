package it.rf.gestagimm.dto;

public class ImmobileConContrattoDTO {

	private Long idImmobile;
	private String descrizione;
	private Double mq;
	private Integer vani;
	private Integer bagni;
	private Double valore;
	private String via;
	private Integer civico;
	private String nomeTipo;
	private Long idTipo;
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
	public String getNomeTipo() {
		return nomeTipo;
	}
	public void setNomeTipo(String nomeTipo) {
		this.nomeTipo = nomeTipo;
	}
	public Long getIdTipo() {
		return idTipo;
	}
	public void setIdTipo(Long idTipo) {
		this.idTipo = idTipo;
	}
	public ImmobileConContrattoDTO(Long idImmobile, String descrizione, Double mq, Integer vani, Integer bagni,
			Double valore, String via, Integer civico, String nomeTipo, Long idTipo) {
		super();
		this.idImmobile = idImmobile;
		this.descrizione = descrizione;
		this.mq = mq;
		this.vani = vani;
		this.bagni = bagni;
		this.valore = valore;
		this.via = via;
		this.civico = civico;
		this.nomeTipo = nomeTipo;
		this.idTipo = idTipo;
	}
	public ImmobileConContrattoDTO() {
		
	}
}
