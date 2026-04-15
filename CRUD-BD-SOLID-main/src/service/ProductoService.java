package service;

import model.Producto;
import repository.IProductoRepository;

import java.util.List;
import java.util.Optional;

public class ProductoService implements IProductoService {

    private final IProductoRepository repository;

    public ProductoService(IProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean crear(Producto producto) {
        validarProducto(producto);
        return repository.crear(producto);
    }

    @Override
    public Optional<Producto> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0.");
        }
        return repository.obtenerPorId(id);
    }

    @Override
    public List<Producto> listarTodos() {
        return repository.obtenerTodos();
    }

    @Override
    public boolean actualizar(Producto producto) {
        if (producto.getId() <= 0) {
            throw new IllegalArgumentException("El ID del producto es inválido.");
        }

        Optional<Producto> existente = repository.obtenerPorId(producto.getId());
        if (existente.isEmpty()) {
            throw new IllegalArgumentException("No se encontró un producto con ID: " + producto.getId());
        }

        validarProducto(producto);
        return repository.actualizar(producto);
    }

    @Override
    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0.");
        }

        Optional<Producto> existente = repository.obtenerPorId(id);
        if (existente.isEmpty()) {
            throw new IllegalArgumentException("No se encontró un producto con ID: " + id);
        }

        return repository.eliminar(id);
    }

    private void validarProducto(Producto producto) {
        String nombre = producto.getNombre();
        String categoria = producto.getCategoria();

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (producto.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (producto.getCantidad() < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía.");
        }
    }
}
