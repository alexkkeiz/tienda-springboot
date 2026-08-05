package tienda.controller;

import tienda.entity.Compra;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tienda.service.CompraServicio;


import java.util.List;

@RestController
@RequestMapping("/compras")
public class CompraController {

    @Autowired
    private CompraServicio compraService;

    @PostMapping
    public Compra guardarCompra(@RequestBody Compra compra){
        return compraService.guardarCompra(compra);
    }

    @GetMapping
    public List<Compra> listaCompra() {
        return compraService.listaCompra();
    }
}
