package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Fattura;

@Repository
public interface FatturaRepository extends JpaRepository<Fattura, Long>{

}
