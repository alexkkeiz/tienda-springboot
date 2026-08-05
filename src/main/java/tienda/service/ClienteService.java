package tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import tienda.entity.Cliente;
import org.springframework.stereotype.Service;
import tienda.repository.ClienteRepository;

import java.util.List;
@Service
public class ClienteService {

@Autowired
    private ClienteRepository clienteRepository;

    public Cliente guardarCliente (Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listaClientes(){
        return clienteRepository.findAll();
    }
}
