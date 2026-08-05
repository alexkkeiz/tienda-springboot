package tienda.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tienda.entity.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long>{
}
