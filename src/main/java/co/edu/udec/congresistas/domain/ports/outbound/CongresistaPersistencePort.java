package co.edu.udec.congresistas.domain.ports.outbound;

import co.edu.udec.congresistas.domain.model.Congresista;
import java.util.List;

public interface CongresistaPersistencePort {

    Congresista guardar(Congresista congresista);

    List<Congresista> listarTodos();

    Congresista buscarPorId(Long id);

    Congresista actualizar(Congresista congresista);

    void eliminar(Long id);
}
