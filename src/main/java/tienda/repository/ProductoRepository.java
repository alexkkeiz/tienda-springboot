package tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tienda.entity.Producto;

public interface ProductoRepository extends JpaRepository <Producto, Long>{
}
