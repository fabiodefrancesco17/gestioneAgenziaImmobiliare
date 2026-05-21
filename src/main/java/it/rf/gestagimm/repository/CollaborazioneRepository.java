package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Collaborazione;
import it.rf.gestagimm.model.Contratto;

import java.util.List;


@Repository
public interface CollaborazioneRepository extends JpaRepository<Collaborazione, Long>{

	List<Collaborazione> findByContrattoCollaborazione(Contratto contrattoCollaborazione);
	
}
