package org.jeruiz.jdbc.transacciones.pool;

import org.jeruiz.jdbc.transacciones.pool.models.Categoria;
import org.jeruiz.jdbc.transacciones.pool.models.Producto;
import org.jeruiz.jdbc.transacciones.pool.repository.CategoriaRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.Repository;
import org.jeruiz.jdbc.transacciones.pool.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;


public class Main {
    public static void main(String[] args) throws SQLException {
            try(Connection conn = ConexionBaseDatos.getConnection()){
                if(conn.getAutoCommit()){
                    conn.setAutoCommit(false);
                }
                try {
                    Repository<Producto> repository = new ProductoRepositorioImpl(conn);
                    Repository<Categoria> repoCategoria = new CategoriaRepositorioImpl(conn);

                    System.out.println("========== Insertar nueva categoria ==========");
                    Categoria categoria = new Categoria();
                    categoria.setNombre("Decoración");
                    Categoria nCategoria = repoCategoria.guardar(categoria);
                    System.out.println("Categoria guardada con éxito: " + nCategoria.getId());

                    System.out.println("========== Insertar nuevo Producto ==========");
                    Producto producto = new Producto();
                    producto.setCategoria(nCategoria);
                    producto.setNombre("Árbol Navidad");
                    producto.setPrecio(300);
                    producto.setFechaRegistro(new Date());
                    producto.setSku("asd27");


                    repository.guardar(producto);
                    System.out.println("Producto guardado con éxito: " + producto.getId());
                    repository.listar().forEach(System.out::println);

                    conn.commit();
                }catch (SQLException e){
                    conn.rollback();
                    e.printStackTrace();
                }
            }

    }
}