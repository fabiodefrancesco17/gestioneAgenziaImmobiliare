package it.rf.gestagimm.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Appuntamento;

@Repository
public interface AppuntamentoRepository extends JpaRepository<Appuntamento, Long>{

	@Query(value = """
			select appuntamento.*
			from appuntamento
			join gestito on gestito.id_appuntamento=appuntamento.id_appuntamento
			where appuntamento.data_appuntamento= :data
			and gestito.id_operatore= :idOperatore
			and appuntamento.id_stato_appuntamento != 3
			order by appuntamento.ora_inizio_appuntamento
			""", nativeQuery = true)
	public List<Appuntamento> appuntamentiOperatoreOccupatiPerData(@Param("data") LocalDate data, @Param("idOperatore") Long idOperatore);
	
	@Query(value = """
			select count(appuntamento.id_appuntamento)
			from appuntamento
			join gestito on gestito.id_appuntamento=appuntamento.id_appuntamento
			where gestito.id_operatore= :idOperatore
			and appuntamento.data_appuntamento= :dataAppuntamento
			and :oraInizio < ora_fine_appuntamento
			and :oraFine > ora_inizio_appuntamento
			and appuntamento.id_stato_appuntamento != 3
			""", nativeQuery = true)
	public Integer appuntamentiOperatoreOccupatiPerDataEOra(@Param("dataAppuntamento") LocalDate dataAppuntamento,
																  @Param("idOperatore") Long idOperatore,
																  @Param("oraInizio") LocalTime oraInizio,
																  @Param("oraFine") LocalTime oraFine);
	
	@Query(value = """
			select appuntamento.*
			from appuntamento
			join gestito on gestito.id_appuntamento=appuntamento.id_appuntamento
			where data_appuntamento= :dataAppuntamento
			and gestito.id_operatore= :idOperatore
			and appuntamento.id_stato_appuntamento != 3
			""", nativeQuery = true)
	public List<Appuntamento> fasceOrarieOccupate(@Param("dataAppuntamento") LocalDate dataAppuntamento, @Param("idOperatore") Long idOperatore);
	
	@Query(value = """
	        select distinct appuntamento.*
	        from appuntamento
	        join gestito on gestito.id_appuntamento = appuntamento.id_appuntamento
	        join contratto on contratto.id_contratto = gestito.id_contratto
	        where appuntamento.data_appuntamento = :dataAppuntamento
	        and appuntamento.id_stato_appuntamento != 3
	        and (
	            gestito.id_operatore = :idOperatore
	            or contratto.id_immobile = :idImmobile)
	        """, nativeQuery = true)
	public List<Appuntamento> fasceOrarieOccupateConImmobileoOperatore(@Param("dataAppuntamento") LocalDate dataAppuntamento, @Param("idOperatore") Long idOperatore, @Param("idImmobile") Long idImmobile);
	
	@Query(value = """
			select appuntamento.* from appuntamento
			join gestito on gestito.id_appuntamento=appuntamento.id_appuntamento
			join contratto on contratto.id_contratto=gestito.id_contratto
			join contrae on contrae.id_contratto=contratto.id_contratto
			where contrae.id_cliente= :idCliente
			and appuntamento.data_appuntamento > :data
			""", nativeQuery = true)
	public List<Appuntamento> appuntamentiCliente(@Param("idCliente") Long idCliente, @Param("data") LocalDate data);
	
	@Query(value = """
			select distinct appuntamento.* 
			from appuntamento
			join gestito on gestito.id_appuntamento=appuntamento.id_appuntamento
			where gestito.id_operatore= :idOperatore
			and appuntamento.data_appuntamento = :dataAppuntamento
			""", nativeQuery = true)
	public List<Appuntamento> appuntamentiOperatore(@Param("idOperatore") Long idOperatore, @Param("dataAppuntamento") LocalDate dataAppuntamento);
	
	@Query(value = """
	        select distinct appuntamento.*
	        from appuntamento
	        join gestito on gestito.id_appuntamento = appuntamento.id_appuntamento
	        join contratto on contratto.id_contratto = gestito.id_contratto
	        where appuntamento.data_appuntamento = :data
	        and appuntamento.id_stato_appuntamento != 3
	        and (
	            gestito.id_operatore = :idOperatore
	            or contratto.id_immobile = :idImmobile)
	        """, nativeQuery = true)
	public List<Appuntamento> appuntamentiPerDataOperatoreOImmobile(@Param("data") LocalDate data, @Param("idOperatore") Long idOperatore, @Param("idImmobile") Long idImmobile);
	
}
