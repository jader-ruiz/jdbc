package closejdbc;

import closejdbc.models.Producto;
import closejdbc.repository.ProductoRepositorioImpl;
import closejdbc.repository.Repository;

public class MainRelacion {
    public static void main(String[] args) {
        Repository<Producto> repo = new ProductoRepositorioImpl();
        System.out.println("==== INSERTAR ====");
        // repo.guardar(new Producto("Microfono Fifine", 30, new Date(),new Categoria(2)));
        System.out.println("==== ELIMINAR ====");
        // repo.eliminar(6);
        System.out.println("==== LISTAR ====");
        repo.listar().forEach(System.out::println);

    }
}
