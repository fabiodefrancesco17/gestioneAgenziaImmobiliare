package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Gestito;

@Repository
public interface GestitoRepository extends JpaRepository<Gestito, Long>{

}
