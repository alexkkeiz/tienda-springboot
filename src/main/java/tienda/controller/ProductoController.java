package tienda.controller;

import tienda.entity.Compra;
import tienda.entity.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tienda.service.CompraServicio;
import tienda.service.ProductoServicio;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoServicio productoService;

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto){
        return productoService.guardarProducto(producto);
    }

    @GetMapping
    public List<Producto> listaProducto() {
        return productoService.listaProducto();
    }
}
