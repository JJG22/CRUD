import controller.ProductoController;
import repository.IProductoRepository;
import repository.ProductoRepository;
import service.IProductoService;
import service.ProductoService;
import util.DatabaseConnection;

public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║          🚀 CRUD JAVA + SQLITE          ║");
        System.out.println("║     Principios SOLID + Capas (MVC)       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        IProductoRepository repository = new ProductoRepository();
        IProductoService service = new ProductoService(repository);
        ProductoController controller = new ProductoController(service);

        controller.iniciar();

        DatabaseConnection.closeConnection();
    }
}
