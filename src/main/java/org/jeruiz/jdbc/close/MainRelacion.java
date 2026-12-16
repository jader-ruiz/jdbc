package org.jeruiz.jdbc.close;

import org.jeruiz.jdbc.close.models.Producto;
import org.jeruiz.jdbc.close.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.close.repository.Repository;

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
