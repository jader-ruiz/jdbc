package org.jeruiz.java.jdbc;

import org.jeruiz.java.jdbc.models.Categoria;
import org.jeruiz.java.jdbc.models.Producto;
import org.jeruiz.java.jdbc.repository.ProductoRepositorioImpl;
import org.jeruiz.java.jdbc.repository.Repository;

import java.util.Date;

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
