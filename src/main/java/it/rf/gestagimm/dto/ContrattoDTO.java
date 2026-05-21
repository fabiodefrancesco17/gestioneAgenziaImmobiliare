package it.rf.gestagimm.dto;

import java.time.LocalDate;

public class ContrattoDTO {

	private Long idContratto;
	private LocalDate dataStipula;
	private LocalDate dataFine;
	private Double percentuale;
	private Long idImmobile;
	private Double importo;
	private String nomeCliente;
	private Long idFormat;
	private Double valoreImmobile;
	private String via;
	private Integer civico;
	private String comune;
	private Long numeroOfferte;
	private Long numeroOfferteSospese;
	
	public ContrattoDTO(Long idContratto, LocalDate dataStipula, LocalDate dataFine, Double percentuale,
			Long idImmobile, Double importo, String nomeCliente, Long idFormat, Double valoreImmobile, String via,
			Integer civico, String comune, Long numeroOfferte, Long numeroOfferteSospese) {
		super();
		this.idContratto = idContratto;
		this.dataStipula = dataStipula;
		this.dataFine = dataFine;
		this.percentuale = percentuale;
		this.idImmobile = idImmobile;
		this.importo = importo;
		this.nomeCliente = nomeCliente;
		this.idFormat = idFormat;
		this.valoreImmobile = valoreImmobile;
		this.via = via;
		this.civico = civico;
		this.comune = comune;
		this.numeroOfferte = numeroOfferte;
		this.numeroOfferteSospese = numeroOfferteSospese;
	}

	public Long getIdContratto() {
		return idContratto;
	}

	public void setIdContratto(Long idContratto) {
		this.idContratto = idContratto;
	}

	public LocalDate getDataStipula() {
		return dataStipula;
	}

	public void setDataStipula(LocalDate dataStipula) {
		this.dataStipula = dataStipula;
	}

	public LocalDate getDataFine() {
		return dataFine;
	}

	public void setDataFine(LocalDate dataFine) {
		this.dataFine = dataFine;
	}

	public Double getPercentuale() {
		return percentuale;
	}

	public void setPercentuale(Double percentuale) {
		this.percentuale = percentuale;
	}

	public Long getIdImmobile() {
		return idImmobile;
	}

	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
	}

	public Double getImporto() {
		return importo;
	}

	public void setImporto(Double importo) {
		this.importo = importo;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public Long getIdFormat() {
		return idFormat;
	}

	public void setIdFormat(Long idFormat) {
		this.idFormat = idFormat;
	}

	public Double getValoreImmobile() {
		return valoreImmobile;
	}

	public void setValoreImmobile(Double valoreImmobile) {
		this.valoreImmobile = valoreImmobile;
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

	public Long getNumeroOfferte() {
		return numeroOfferte;
	}

	public void setNumeroOfferte(Long numeroOfferte) {
		this.numeroOfferte = numeroOfferte;
	}

	public Long getNumeroOfferteSospese() {
		return numeroOfferteSospese;
	}

	public void setNumeroOfferteSospese(Long numeroOfferteSospese) {
		this.numeroOfferteSospese = numeroOfferteSospese;
	}

	public ContrattoDTO() {
		
	}
	
}
