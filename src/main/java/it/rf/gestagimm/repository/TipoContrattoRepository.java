package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Format;
import it.rf.gestagimm.model.TipoContratto;

@Repository
public interface TipoContrattoRepository extends JpaRepository<TipoContratto, Long>{

	List<TipoContratto> findByFormatContratto(Format formatContratto);
	
	@Query(value = """
			select tipo_contratto.*
			from tipo_contratto
			where id_tipo_contratto in (7, :idTipoContratto)
			""", nativeQuery = true)
	public List<TipoContratto> listaContrattiAcquirente(@Param("idTipoContratto") Long idTipoContratto);
	
}
