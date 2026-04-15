package repository;

import model.Producto;
import java.util.List;
import java.util.Optional;

public interface IProductoRepository {

    boolean crear(Producto producto);

    Optional<Producto> obtenerPorId(int id);

    List<Producto> obtenerTodos();

    boolean actualizar(Producto producto);

    boolean eliminar(int id);
}
