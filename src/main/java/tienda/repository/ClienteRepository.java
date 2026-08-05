package tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tienda.entity.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Long>{

}
