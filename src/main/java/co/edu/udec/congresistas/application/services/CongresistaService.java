package co.edu.udec.congresistas.application.services;

import co.edu.udec.congresistas.domain.model.Congresista;
import co.edu.udec.congresistas.domain.ports.inbound.CongresistaServicePort;
import co.edu.udec.congresistas.domain.ports.outbound.CongresistaPersistencePort;

import java.util.List;

public class CongresistaService implements CongresistaServicePort {

    private final CongresistaPersistencePort persistence;

    public CongresistaService(CongresistaPersistencePort persistence) {
        this.persistence = persistence;
    }

    @Override
    public Congresista crearCongresista(String nombre, String correo) {
        Congresista c = new Congresista(null, nombre, correo);
        return persistence.guardar(c);
    }

    @Override
    public List<Congresista> listarCongresistas() {
        return persistence.listarTodos();
    }

    @Override
    public Congresista obtenerCongresistaPorId(Long id) {
        return persistence.buscarPorId(id);
    }

    @Override
    public Congresista actualizarCongresista(Long id, String nombre, String correo) {
        Congresista c = new Congresista(id, nombre, correo);
        return persistence.actualizar(c);
    }

    @Override
    public void eliminarCongresista(Long id) {
        persistence.eliminar(id);
    }
}
