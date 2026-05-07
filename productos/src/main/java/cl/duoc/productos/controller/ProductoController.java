package cl.duoc.productos.controller;

import cl.duoc.productos.model.Producto;
import cl.duoc.productos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<String> crear(@Valid @RequestBody Producto producto) {
        service.guardar(producto);
        return new ResponseEntity<>("Producto guardado!", HttpStatus.CREATED);
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<String> eliminar(@PathVariable String nombre) {
        boolean eliminado = service.eliminar(nombre);
        if (eliminado) {
            return ResponseEntity.ok("Producto eliminado exitosamente");
        }
        return new ResponseEntity<>("No se encontró el producto con ese nombre", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<String> manejarValidacion(org.springframework.web.bind.MethodArgumentNotValidException ex) {
        String mensaje = Objects.requireNonNull(ex.getBindingResult().getFieldError()).getDefaultMessage();
        return new ResponseEntity<>("Error : " + mensaje, HttpStatus.BAD_REQUEST);
    }
}