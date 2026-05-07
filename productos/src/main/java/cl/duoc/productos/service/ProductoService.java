package cl.duoc.productos.service;

import cl.duoc.productos.model.Producto;
import cl.duoc.productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public List<Producto> obtenerTodos() {
        return repository.findAll();
    }

    public void guardar(Producto producto) {
        repository.save(producto);
    }

    public boolean eliminar(String nombre) {
        if (repository.existsById(nombre)) {
            repository.deleteById(nombre);
            return true;
        }
        return false;
    }
}