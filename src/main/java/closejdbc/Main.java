package closejdbc;

import closejdbc.models.Producto;
import closejdbc.repository.ProductoRepositorioImpl;
import closejdbc.repository.Repository;
import closejdbc.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            Repository<Producto> repository = new ProductoRepositorioImpl();
            System.out.println("======= Listar =======");
            repository.listar().forEach(System.out::println);

            System.out.println("======= Obtener por id =======");
            System.out.println(repository.porId(1));

            System.out.println("======= Insertar nuevo producto =======");
            /*
            repository.guardar(new Producto("papel higiénico", 6, new Date()));
            System.out.println("Producto guardado con éxito");
             */
            // repository.listar().forEach(System.out::println);

            System.out.println("======= Modificar =======");
            // repository.guardar(new Producto(100,"papel higiénico profesional", 4));
            // repository.listar().forEach(System.out::println);

            System.out.println("======= Eliminar =======");
            // repository.eliminar(5);
    }
}