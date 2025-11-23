package co.edu.udec.congresistas.infrastructure.rest;

import co.edu.udec.congresistas.domain.model.Congresista;
import co.edu.udec.congresistas.domain.ports.inbound.CongresistaServicePort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/congresistas")
public class CongresistaController {

    private final CongresistaServicePort service;

    public CongresistaController(CongresistaServicePort service) {
        this.service = service;
    }

    @PostMapping
    public Congresista crear(@RequestBody Congresista c) {
        return service.crearCongresista(c.getNombre(), c.getCorreo());
    }

    @GetMapping
    public List<Congresista> listar() {
        return service.listarCongresistas();
    }

    @GetMapping("/{id}")
    public Congresista obtener(@PathVariable Long id) {
        return service.obtenerCongresistaPorId(id);
    }

    @PutMapping("/{id}")
    public Congresista actualizar(@PathVariable Long id, @RequestBody Congresista c) {
        return service.actualizarCongresista(id, c.getNombre(), c.getCorreo());
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarCongresista(id);
    }
}
