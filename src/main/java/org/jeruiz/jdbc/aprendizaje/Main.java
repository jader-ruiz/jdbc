package org.jeruiz.jdbc.aprendizaje;

import org.jeruiz.jdbc.aprendizaje.models.Producto;
import org.jeruiz.jdbc.aprendizaje.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.aprendizaje.repository.Repository;
import org.jeruiz.jdbc.aprendizaje.util.ConexionBaseDatos;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        // try with resources, without .close();
        try (Connection conn = ConexionBaseDatos.getInstance()) {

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
            repository.listar().forEach(System.out::println);

            System.out.println("======= Modificar =======");
            // repository.guardar(new Producto(100,"papel higiénico profesional", 4));
            repository.listar().forEach(System.out::println);

            System.out.println("======= Eliminar =======");
            // repository.eliminar(5);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}