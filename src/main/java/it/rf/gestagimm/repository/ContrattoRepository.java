package it.rf.gestagimm.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.dto.ContrattoDTO;
import it.rf.gestagimm.dto.ContrattoOpeEstDTO;
import it.rf.gestagimm.model.Contratto;

@Repository
public interface ContrattoRepository extends JpaRepository<Contratto, Long>{

	@Query(value="""
			select contratto.id_contratto as idContratto, contratto.data_stipula_contratto as dataStipula,
			contratto.data_fine_contratto as dataFine, contratto.percentuale_concordata_contratto as percentuale,
			contratto.id_immobile as idImmobile,contratto.importo_contratto as importo, cliente.nome_cliente as nomeCliente,
            tipo_contratto.id_format as idFormat, immobile.val_immobile as valoreImmobile, indirizzo.via as via, indirizzo.n_civico as civico,
            indirizzo.nome_comune as comune,
			(select count(offerta.id_offerta)
                from offerta
                where contratto.id_contratto=offerta.id_contratto
			) as numeroOfferte,
			 (select count(offerta.id_stato_offerta)
				from offerta
				where offerta.id_contratto = contratto.id_contratto
                and offerta.id_stato_offerta = "2"
            ) as numeroOfferteSospese
			from contratto 
			join contrae on contrae.id_contratto=contratto.id_contratto
			join cliente on contrae.id_cliente=cliente.id_cliente
            join tipo_contratto on tipo_contratto.id_tipo_contratto=contratto.id_tipo_contratto
            join immobile on immobile.id_immobile=contratto.id_immobile
            join indirizzo on indirizzo.id_indirizzo=immobile.id_indirizzo
            join gestito on gestito.id_contratto=contratto.id_contratto
			and contratto.data_fine_contratto> :data
			and contrae.id_cliente = :idCliente
			and tipo_contratto.id_format = 1
			and tipo_contratto.id_tipo_contratto != 1
			and gestito.id_operatore = :idOperatore
			and not exists(
			select 1 
			from offerta
			where offerta.id_contratto=contratto.id_contratto
			and offerta.id_stato_offerta= "1"
			)
			order by idContratto
			""", nativeQuery = true)
	public List<ContrattoDTO> listaContrattiAttivi(@Param("data") LocalDate data, @Param("idCliente") Long idCliente, @Param("idOperatore") Long idOperatore);
	
	@Query(value = """
			select contratto.* 
			from contratto
			join offerta on offerta.id_contratto=contratto.id_contratto
			where offerta.id_offerta= :idOfferta
			""", nativeQuery = true)
	public Contratto idContrattoPerOfferta(@Param("idOfferta") Long idOfferta);
	
	@Query(value = """
			select contratto.*
			from contratto
			where contratto.id_immobile = :idImmobile
			and contratto.id_tipo_contratto = :idTipoContratto
			and contratto.id_stato_contratto = 1
			and contratto.data_fine_contratto > :data
			order by contratto.data_stipula_contratto desc, contratto.id_contratto desc
			limit 1
			""", nativeQuery = true)
	public Contratto contrattoPerImmobileTipoContratto(@Param("idImmobile") Long idImmobile, @Param("idTipoContratto") Long idTipoContratto, @Param("data") LocalDate data);
	@Query(value = """
			select distinct contratto.id_contratto as idContratto,
	            contratto.data_stipula_contratto as dataStipula,
	            contratto.data_fine_contratto as dataFine,
	            contratto.percentuale_concordata_contratto as percentuale,
	            immobile.descrizione_immobile as descrizioneImmobile,
	            tipo_contratto.nome_tipo_contratto as nomeTipoContratto,
	            stato_contratto.nome_stato_contratto as nomeStatoContratto,
	            (
	                select count(*)
	                from collaborazione
	                where collaborazione.id_contratto = contratto.id_contratto
	            ) as numeroOperatoriEsterni
	        from contratto
            join contrae on contratto.id_contratto=contrae.id_contratto
	        join immobile on immobile.id_immobile = contratto.id_immobile
	        join tipo_contratto on tipo_contratto.id_tipo_contratto = contratto.id_tipo_contratto
	        join stato_contratto on stato_contratto.id_stato_contratto = contratto.id_stato_contratto
	        where contrae.id_cliente = :idCliente
	        order by contratto.id_contratto
			""", nativeQuery = true)
	public List<ContrattoOpeEstDTO> listaContrattiCount(@Param("idCliente") Long idCliente);
	
}
