package it.rf.gestagimm.dto;

import java.time.LocalDate;

public class ContrattoOpeEstDTO {

	private Long idContratto;
	private LocalDate dataStipula;
	private LocalDate dataFine;
	private Double percentuale;
	private String descrizioneImmobile;
	private String nomeTipoContratto;
	private String nomeStatoContratto;
	private Long numeroOperatoriEsterni;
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
	public String getDescrizioneImmobile() {
		return descrizioneImmobile;
	}
	public void setDescrizioneImmobile(String descrizioneImmobile) {
		this.descrizioneImmobile = descrizioneImmobile;
	}
	public String getNomeTipoContratto() {
		return nomeTipoContratto;
	}
	public void setNomeTipoContratto(String nomeTipoContratto) {
		this.nomeTipoContratto = nomeTipoContratto;
	}
	public String getNomeStatoContratto() {
		return nomeStatoContratto;
	}
	public void setNomeStatoContratto(String nomeStatoContratto) {
		this.nomeStatoContratto = nomeStatoContratto;
	}
	public Long getNumeroOperatoriEsterni() {
		return numeroOperatoriEsterni;
	}
	public void setNumeroOperatoriEsterni(Long numeroOperatoriEsterni) {
		this.numeroOperatoriEsterni = numeroOperatoriEsterni;
	}
	public ContrattoOpeEstDTO(Long idContratto, LocalDate dataStipula, LocalDate dataFine, Double percentuale,
			String descrizioneImmobile, String nomeTipoContratto, String nomeStatoContratto,
			Long numeroOperatoriEsterni) {
		super();
		this.idContratto = idContratto;
		this.dataStipula = dataStipula;
		this.dataFine = dataFine;
		this.percentuale = percentuale;
		this.descrizioneImmobile = descrizioneImmobile;
		this.nomeTipoContratto = nomeTipoContratto;
		this.nomeStatoContratto = nomeStatoContratto;
		this.numeroOperatoriEsterni = numeroOperatoriEsterni;
	}
	
	public ContrattoOpeEstDTO() {
		
	}
	
}
