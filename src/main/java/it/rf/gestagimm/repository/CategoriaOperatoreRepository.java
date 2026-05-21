package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.CategoriaOperatore;

@Repository
public interface CategoriaOperatoreRepository extends JpaRepository<CategoriaOperatore, Long>{

}
