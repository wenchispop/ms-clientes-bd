package cl.duoc.app.ms_clientes_db.repository;

import cl.duoc.app.ms_clientes_db.model.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
