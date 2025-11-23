package co.edu.udec.congresistas.infrastructure.repository;

import co.edu.udec.congresistas.domain.model.Congresista;
import co.edu.udec.congresistas.domain.ports.outbound.CongresistaPersistencePort;
import co.edu.udec.congresistas.infrastructure.entity.CongresistaEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CongresistaJpaAdapter implements CongresistaPersistencePort {

    private final SpringDataCongresistaRepository repository;

    public CongresistaJpaAdapter(SpringDataCongresistaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Congresista guardar(Congresista c) {
        CongresistaEntity e = new CongresistaEntity(null, c.getNombre(), c.getCorreo());
        CongresistaEntity saved = repository.save(e);
        return new Congresista(saved.getId(), saved.getNombre(), saved.getCorreo());
    }

    @Override
    public List<Congresista> listarTodos() {
        return repository.findAll().stream()
                .map(e -> new Congresista(e.getId(), e.getNombre(), e.getCorreo()))
                .collect(Collectors.toList());
    }

    @Override
    public Congresista buscarPorId(Long id) {
        CongresistaEntity e = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe congresista con id " + id));
        return new Congresista(e.getId(), e.getNombre(), e.getCorreo());
    }

    @Override
    public Congresista actualizar(Congresista c) {
        CongresistaEntity e = new CongresistaEntity(c.getId(), c.getNombre(), c.getCorreo());
        CongresistaEntity saved = repository.save(e);
        return new Congresista(saved.getId(), saved.getNombre(), saved.getCorreo());
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
