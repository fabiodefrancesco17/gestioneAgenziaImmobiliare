package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.StatoOfferta;
import java.util.List;


@Repository
public interface StatoOffertaRepository extends JpaRepository<StatoOfferta, Long>{

	List<StatoOfferta> findByIdStatoOffertaNot(Long idStatoOfferta);
	
}
