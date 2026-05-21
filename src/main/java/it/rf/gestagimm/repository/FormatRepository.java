package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Format;

@Repository
public interface FormatRepository extends JpaRepository<Format, Long> {

}
