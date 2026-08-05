package tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tienda.entity.Compra;
import tienda.repository.CompraRepository;

import java.util.List;
@Service
public class CompraServicio {

    @Autowired
    private CompraRepository compraRepository;

    public Compra guardarCompra (Compra compra) {
        return compraRepository.save(compra);
    }

    public List<Compra> listaCompra() {
        return compraRepository.findAll();
    }
}
