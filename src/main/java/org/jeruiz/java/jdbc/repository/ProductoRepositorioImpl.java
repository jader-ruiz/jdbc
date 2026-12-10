package org.jeruiz.java.jdbc.repository;

import org.jeruiz.java.jdbc.models.Producto;
import org.jeruiz.java.jdbc.util.ConexionBaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioImpl implements Repository<Producto>{

    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();

        try(Statement stmt = getConnection().createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM productos")) {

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

        try(PreparedStatement stmt = getConnection().
                prepareStatement("SELECT * FROM productos WHERE id = ?")){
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
            sql = "UPDATE productos SET nombre=?, precio=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos(nombre, precio, fecha_registro) VALUES(?, ?, ?)";
        }
        try(PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setString(1,producto.getNombre());
            stmt.setInt(2,producto.getPrecio());
            if (producto.getId() > 0) {
                stmt.setInt(3,producto.getId());
            } else {
                stmt.setDate(3,new Date(producto.getFechaRegistro().getTime()));
            }
            stmt.executeUpdate(); // no ResultSet porque no devuelve nada
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(int id) {
        try(PreparedStatement stmt = getConnection().prepareStatement("DELETE FROM productos WHERE id=?")){
            stmt.setInt(1,id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static Producto createProducto(ResultSet rs) throws SQLException {
        return new Producto(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDate(4));
    }
}
