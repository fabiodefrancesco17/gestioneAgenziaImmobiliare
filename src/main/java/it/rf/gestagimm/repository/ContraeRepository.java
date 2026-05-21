package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Contrae;

@Repository
public interface ContraeRepository extends JpaRepository<Contrae, Long> {

}
