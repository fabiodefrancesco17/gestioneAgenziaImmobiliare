package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Contratto;
import it.rf.gestagimm.model.Offerta;
import java.util.List;


@Repository
public interface OffertaRepository extends JpaRepository<Offerta, Long>{

	List<Offerta> findByContrattoOfferta(Contratto contrattoOfferta);
	
	@Query(value = """
			select offerta.*
			from offerta
			join contratto on contratto.id_contratto=offerta.id_contratto
			join immobile on immobile.id_immobile=contratto.id_immobile
			join contrae on contrae.id_contratto=contratto.id_contratto
			where contratto.id_immobile= :idImmobile
			""", nativeQuery = true)
	public List<Offerta> listaOfferteAppartamento(@Param("idImmobile") Long idImmobile);
}
