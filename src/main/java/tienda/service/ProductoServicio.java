package tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tienda.entity.Producto;
import tienda.repository.ProductoRepository;

import java.util.List;
@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto guardarProducto (Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> listaProducto(){
        return productoRepository.findAll();
    }
}
