package org.jeruiz.jdbc.transacciones.pool;

import org.jeruiz.jdbc.transacciones.pool.models.Categoria;
import org.jeruiz.jdbc.transacciones.pool.models.Producto;
import org.jeruiz.jdbc.transacciones.pool.repository.CategoriaRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.Repository;
import org.jeruiz.jdbc.transacciones.pool.servicio.CatalogoServicio;
import org.jeruiz.jdbc.transacciones.pool.servicio.Servicio;
import org.jeruiz.jdbc.transacciones.pool.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;


public class Main {
    public static void main(String[] args) throws SQLException {

        Servicio servicio = new CatalogoServicio();

        System.out.println("========== Insertar nueva categoria ==========");
        Categoria categoria = new Categoria();
        categoria.setNombre("Gaming");

        System.out.println("========== Insertar nuevo Producto ==========");
        Producto producto = new Producto();
        producto.setNombre("PS5");
        producto.setPrecio(650);
        producto.setFechaRegistro(new Date());
        producto.setSku("asd33");

        servicio.guardarProductoConCategoria(producto,categoria);

        System.out.println("Producto guardado con éxito: " + producto.getId());
        servicio.listar().forEach(System.out::println);


    }
}