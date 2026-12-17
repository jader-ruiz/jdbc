package org.jeruiz.jdbc.transacciones.singleton.repository;

import org.jeruiz.jdbc.transacciones.singleton.models.Categoria;
import org.jeruiz.jdbc.transacciones.singleton.models.Producto;
import org.jeruiz.jdbc.transacciones.singleton.util.ConexionBaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioImpl implements Repository<Producto> {

    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();

        try(Statement stmt = getConnection().createStatement();
            ResultSet rs = stmt.executeQuery("SELECT p.*, c.nombre AS categoria FROM productos AS p " +
                    "INNER JOIN categorias AS c ON (p.categoria_id = c.id)")) {

            while(rs.next()){
                Producto p = createProducto(rs);
                productos.add(p);
            }

        }
        return productos;
    }

    @Override
    public Producto porId(int id) throws SQLException {
        Producto p = null;

        try(PreparedStatement stmt = getConnection().
                prepareStatement("SELECT p.*, c.nombre AS categoria FROM productos AS p " +
                        "INNER JOIN categorias AS c ON (p.categoria_id = c.id) WHERE p.id = ?")){
            stmt.setInt(1,id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    p = createProducto(rs);
                }
            }

        }

        return p;
    }

    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        if (producto.getId() > 0) {
            sql = "UPDATE productos SET nombre=?, precio=?, categoria_id=?, sku=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos(nombre, precio, categoria_id, fecha_registro, sku) VALUES(?, ?, ?, ?, ?)";
        }
        try(PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setString(1,producto.getNombre());
            stmt.setInt(2,producto.getPrecio());
            stmt.setInt(3,producto.getCategoria().getId());
            stmt.setString(producto.getId() > 0 ? 4 : 5, producto.getSku());

            if (producto.getId() > 0) {
                stmt.setInt(5,producto.getId());
            } else {
                stmt.setDate(4,new Date(producto.getFechaRegistro().getTime()));

            }
            stmt.executeUpdate(); // no ResultSet porque no devuelve nada
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try(PreparedStatement stmt = getConnection().prepareStatement("DELETE FROM productos WHERE id=?")){
            stmt.setInt(1,id);
            stmt.executeUpdate();

        }
    }

    private static Producto createProducto(ResultSet rs) throws SQLException {
        Producto producto = new Producto();
        producto.setId(rs.getInt("id"));
        producto.setNombre(rs.getString("nombre"));
        producto.setPrecio(rs.getInt("precio"));
        producto.setFechaRegistro(rs.getDate("fecha_registro"));
        producto.setCategoria(new Categoria(rs.getInt("categoria_id"), rs.getString("categoria")));
        producto.setSku(rs.getString("sku"));
        return producto;
    }
}
