package org.jeruiz.jdbc.aprendizaje.closejdbc;

import org.jeruiz.jdbc.aprendizaje.closejdbc.models.Producto;
import org.jeruiz.jdbc.aprendizaje.closejdbc.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.aprendizaje.closejdbc.repository.Repository;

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
