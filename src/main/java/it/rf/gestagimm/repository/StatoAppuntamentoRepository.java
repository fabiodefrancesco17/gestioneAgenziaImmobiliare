package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.StatoAppuntamento;

@Repository
public interface StatoAppuntamentoRepository extends JpaRepository<StatoAppuntamento, Long>{

	public List<StatoAppuntamento> findByIdStatoAppuntamentoNot(Long idStato);
	
}
