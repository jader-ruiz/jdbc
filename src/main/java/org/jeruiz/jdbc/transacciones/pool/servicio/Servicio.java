package org.jeruiz.jdbc.transacciones.pool.servicio;

import org.jeruiz.jdbc.transacciones.pool.models.Categoria;
import org.jeruiz.jdbc.transacciones.pool.models.Producto;

import java.sql.SQLException;
import java.util.List;

public interface Servicio {
    List<Producto> listar() throws SQLException;
    Producto porId(Integer id) throws SQLException;
    Producto guardar(Producto producto) throws SQLException;
    void eliminar(Integer id) throws SQLException;
    void guardarProductoConCategoria(Producto producto, Categoria categoria) throws SQLException;
    List<Categoria> listarCategoria() throws SQLException;
    Categoria guardarCategoria(Categoria categoria) throws SQLException;
    Categoria porIdCategoria(Integer id) throws SQLException;
    void eliminarCategoria(Integer id) throws SQLException;
}
