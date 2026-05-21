package it.rf.gestagimm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.dto.OperatoreDTO;
import it.rf.gestagimm.model.Operatore;
import java.util.List;


@Repository
public interface OperatoreRepository extends JpaRepository<Operatore, Long>{

	Optional<Operatore> findByCfOperatore(String cfOperatore);
	
	Optional<Operatore> findByUserOperatoreAndPasswordOperatore(String user, String password);
	
	@Query(value = """
			 select 
            operatore.id_operatore,
            operatore.nome_operatore,
            operatore.cognome_operatore,
            operatore.cf_operatore,
            operatore.user_operatore,
            operatore.password_operatore,
            operatore.id_categoria_operatore,
            categoria_operatore.nome_categoria_operatore
			from operatore
			join categoria_operatore on categoria_operatore.id_categoria_operatore=operatore.id_categoria_operatore
			""", nativeQuery = true)
	List<OperatoreDTO> listaOperatori();
	
}
