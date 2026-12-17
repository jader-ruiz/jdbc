package org.jeruiz.jdbc.transacciones.singleton;

import org.jeruiz.jdbc.transacciones.singleton.models.Categoria;
import org.jeruiz.jdbc.transacciones.singleton.models.Producto;
import org.jeruiz.jdbc.transacciones.singleton.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.transacciones.singleton.repository.Repository;
import org.jeruiz.jdbc.transacciones.singleton.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = ConexionBaseDatos.getInstance()) {

            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }

            try{ // SE HACE UN TRY ACA PARA NO CERRAR LA CONEXION, SI NO NO SE HACE ROLLBACK
                Repository<Producto> repository = new ProductoRepositorioImpl();

                System.out.println("======= Listar =======");
                repository.listar().forEach(System.out::println);

                System.out.println("======= Insertar =======");
                Producto nuevo = new Producto();
                nuevo.setNombre("toalla");
                nuevo.setPrecio(60);
                nuevo.setFechaRegistro(new Date());
                nuevo.setCategoria(new Categoria(1));
                nuevo.setSku("PAP-001");
                repository.guardar(nuevo);

                System.out.println("======= Editar =======");
                Producto producto = repository.porId(4);
                if (producto != null) {
                    producto.setNombre("papel higienico profesional");
                    producto.setPrecio(100);
                    producto.setSku("asd23");
                    repository.guardar(producto);
                }

                /*System.out.println("======= Eliminar =======");
                repository.eliminar(5);*/

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }

        }
    }
}
