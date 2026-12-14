package org.jeruiz.jdbc.aprendizaje.closejdbc.repository;

import org.jeruiz.jdbc.aprendizaje.closejdbc.models.Categoria;
import org.jeruiz.jdbc.aprendizaje.closejdbc.models.Producto;
import org.jeruiz.jdbc.aprendizaje.closejdbc.util.ConexionBaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioImpl implements Repository<Producto> {

    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();

        try(Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT p.*, c.nombre AS categoria FROM productos AS p " +
                    "INNER JOIN categorias AS c ON (p.categoria_id = c.id)")
            ){

            while(rs.next()){
                Producto p = createProducto(rs);
                productos.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    @Override
    public Producto porId(int id) {
        Producto p = null;

        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT p.*, c.nombre AS categoria FROM productos AS p " +
                        "INNER JOIN categorias AS c ON (p.categoria_id = c.id) WHERE p.id = ?")
            ){
            stmt.setInt(1,id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    p = createProducto(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return p;
    }

    @Override
    public void guardar(Producto producto) {
        String sql;
        if (producto.getId() > 0) {
            sql = "UPDATE productos SET nombre=?, precio=?, categoria_id=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos(nombre, precio, categoria_id, fecha_registro) VALUES(?, ?, ?, ?)";
        }
        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
            ) {

            stmt.setString(1,producto.getNombre());
            stmt.setInt(2,producto.getPrecio());
            stmt.setInt(3,producto.getCategoria().getId());

            if (producto.getId() > 0) {
                stmt.setInt(4,producto.getId());
            } else {
                stmt.setDate(4,new Date(producto.getFechaRegistro().getTime()));

            }
            stmt.executeUpdate(); // no ResultSet porque no devuelve nada
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(int id) {
        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM productos WHERE id=?")){
            stmt.setInt(1,id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static Producto createProducto(ResultSet rs) throws SQLException {
        return new Producto(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDate(4), new Categoria(rs.getInt("categoria_id"),rs.getString("categoria")));
    }
}
