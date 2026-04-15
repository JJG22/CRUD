package service;

import model.Producto;
import java.util.List;
import java.util.Optional;

public interface IProductoService {

    boolean crear(Producto producto);

    Optional<Producto> buscarPorId(int id);

    List<Producto> listarTodos();

    boolean actualizar(Producto producto);

    boolean eliminar(int id);
}
