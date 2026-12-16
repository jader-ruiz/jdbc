package org.jeruiz.jdbc.pool;

import org.jeruiz.jdbc.pool.models.Categoria;
import org.jeruiz.jdbc.pool.models.Producto;
import org.jeruiz.jdbc.pool.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.pool.repository.Repository;

import java.util.Date;

public class MainRelacion {
    public static void main(String[] args) {
        Repository<Producto> repo = new ProductoRepositorioImpl();
        System.out.println("==== INSERTAR ====");
        // repo.guardar(new Producto("Teclado Mecanico", 50, new Date(),new Categoria(2)));
        System.out.println("==== ELIMINAR ====");
        // repo.eliminar(8);
        System.out.println("==== LISTAR ====");
        repo.listar().forEach(System.out::println);

    }
}
