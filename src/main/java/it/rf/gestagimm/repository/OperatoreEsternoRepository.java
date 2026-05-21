package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.OperatoreEsterno;
import java.util.List;
import java.util.Optional;


@Repository
public interface OperatoreEsternoRepository extends JpaRepository<OperatoreEsterno, Long>{

	public Optional<OperatoreEsterno> findByCfOperatoreEsterno(String cfOperatoreEsterno);
	
}
