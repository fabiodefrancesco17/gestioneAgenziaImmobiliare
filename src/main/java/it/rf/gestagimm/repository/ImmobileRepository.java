package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.dto.ImmobileConContrattoDTO;
import it.rf.gestagimm.dto.ImmobileConOfferteDTO;
import it.rf.gestagimm.model.Immobile;
import java.util.List;


@Repository
public interface ImmobileRepository extends JpaRepository<Immobile, Long> {

	@Query(value = """
			select immobile.* from immobile 
			join contratto on contratto.id_immobile=immobile.id_immobile
			join gestito on gestito.id_contratto=contratto.id_contratto
			join appuntamento on appuntamento.id_appuntamento=gestito.id_appuntamento
			where appuntamento.id_appuntamento= :idAppuntamento
			""",nativeQuery = true)
	public Immobile cercaImmobilePerIdAppuntamento(@Param ("idAppuntamento") Long idAppuntamento);
	
	List<Immobile> findByOccupato(Boolean occupato);
	
	@Query(value = """
			select distinct	immobile.id_immobile as idImmobile,
			immobile.descrizione_immobile as descrizione, immobile.mq_immobile as mq, 
			immobile.n_vani_immobile as vani, immobile.n_bagni_immobile as bagni,
			immobile.val_immobile as valore,
	        indirizzo.via as via, indirizzo.n_civico as civico, indirizzo.nome_comune as comune,
	        contrae.id_cliente as idCliente,
	        (select count(offerta.id_offerta)
				from offerta
				join contratto on contratto.id_contratto=offerta.id_contratto
	            where contratto.id_immobile=immobile.id_immobile
	            and offerta.id_stato_offerta not in (1, 3)
	        ) as numeroOfferte
	        from immobile 
	        join indirizzo on indirizzo.id_indirizzo=immobile.id_indirizzo
	        join contratto on contratto.id_immobile=immobile.id_immobile
	        join contrae on contrae.id_contratto=contratto.id_contratto
	        where immobile.occupato=false
	        and contrae.id_cliente = :idCliente
	        and contratto.id_tipo_contratto in (4, 6)
			""", nativeQuery = true)
	public List<ImmobileConOfferteDTO> immobileConNOfferte(@Param("idCliente") Long idCliente);
	
	@Query(value = """
			select immobile.* from immobile
			join contratto on contratto.id_immobile=immobile.id_immobile
			join offerta on offerta.id_contratto=contratto.id_contratto
			where offerta.id_offerta= :idOfferta
			""", nativeQuery = true)
	public Immobile cercaImmobilePerOfferta(@Param("idOfferta") Long idOfferta);
	
	@Query(value = """
			select distinct immobile.id_immobile as idImmobile, immobile.descrizione_immobile as descrizione, immobile.mq_immobile as mq,
			immobile.n_vani_immobile as vani, immobile.n_bagni_immobile as bagni, immobile.val_immobile as valore,
			indirizzo.via as via, indirizzo.n_civico as civico, tipo_contratto.nome_tipo_contratto as nomeTipo, tipo_contratto.id_tipo_contratto as idTipo
			from immobile
            join indirizzo on indirizzo.id_indirizzo=immobile.id_indirizzo
			join contratto on contratto.id_immobile=immobile.id_immobile
            join tipo_contratto on tipo_contratto.id_tipo_contratto=contratto.id_tipo_contratto
			where immobile.occupato="false"
			and contratto.id_tipo_contratto in (4, 6)
			""", nativeQuery = true)
	public List<ImmobileConContrattoDTO> trovaImmobiliConContrattoDisponibili();
}
