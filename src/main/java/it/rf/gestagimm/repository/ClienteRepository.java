package it.rf.gestagimm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.rf.gestagimm.model.Cliente;
import java.util.List;
import java.util.Optional;


@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>{

	public Optional<Cliente> findByCfCliente(String cfCliente);

	@Query(value = """
			select distinct cliente.* from cliente
			join contrae on cliente.id_cliente=contrae.id_cliente
			join contratto on contratto.id_contratto=contrae.id_contratto
			join gestito on gestito.id_contratto=contratto.id_contratto
			where gestito.id_appuntamento= :idAppuntamento
			""", nativeQuery = true)
	public Cliente trovaClientePerAppuntamento(@Param("idAppuntamento") Long idAppuntamento);

	public Optional<Cliente> findByUsernameClienteAndPasswordCliente(String user, String password);

}
