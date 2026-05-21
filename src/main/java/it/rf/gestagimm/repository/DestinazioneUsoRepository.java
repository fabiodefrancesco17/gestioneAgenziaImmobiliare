package it.rf.gestagimm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.DestinazioneUso;

@Repository
public interface DestinazioneUsoRepository extends JpaRepository<DestinazioneUso, Long> {

	List<DestinazioneUso> findByIdDestinazioneUsoNot(Long idDestinazioneUso);
	
}
