package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.dto.ContieneDTO;
import it.rf.gestagimm.model.Contiene;
import it.rf.gestagimm.model.Immobile;

@Repository
public interface ContieneRepository extends JpaRepository<Contiene, Long>{

	@Query(value = """
			select 	
			pertinenza.nome_pertinenza as nome, contiene.descrizione_contiene as descrizione, 
			contiene.mq_contiene as mq, contiene.esterno_contiene as esterno, contiene.legittimo_contiene as legittimo
			from contiene
			join pertinenza on pertinenza.id_pertinenza=contiene.id_pertinenza
			where contiene.id_immobile= :idImmobile
			""", nativeQuery = true)
	public List<ContieneDTO> elencoPertinenzeImmobile (@Param("idImmobile") Long idImmobile);

	@Query(value = """
			select contiene.* from contiene
			join immobile on contiene.id_immobile=immobile.id_immobile 
			join contratto on contratto.id_immobile=immobile.id_immobile
			join gestito on gestito.id_contratto=contratto.id_contratto
			join appuntamento on appuntamento.id_appuntamento=gestito.id_appuntamento
			where appuntamento.id_appuntamento= :idAppuntamento
			""", nativeQuery = true)
	public List<Contiene> elencoPertinenzeImmobilePerIdAppuntamento (@Param("idAppuntamento") Long idAppuntamento);
	
}
