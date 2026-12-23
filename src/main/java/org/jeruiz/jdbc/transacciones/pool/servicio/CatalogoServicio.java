package org.jeruiz.jdbc.transacciones.pool.servicio;

import org.jeruiz.jdbc.transacciones.pool.models.Categoria;
import org.jeruiz.jdbc.transacciones.pool.models.Producto;
import org.jeruiz.jdbc.transacciones.pool.repository.CategoriaRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.ProductoRepositorioImpl;
import org.jeruiz.jdbc.transacciones.pool.repository.Repository;
import org.jeruiz.jdbc.transacciones.pool.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class CatalogoServicio implements Servicio{
    private Repository<Producto> productoRepository;
    private Repository<Categoria> categoriaRepository;

    public CatalogoServicio() {
        this.productoRepository = new ProductoRepositorioImpl();
        this.categoriaRepository = new CategoriaRepositorioImpl();
    }

    @Override
    public List<Producto> listar() throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            productoRepository.setConn(conn);
            return productoRepository.listar();
        }

    }

    @Override
    public Producto porId(Integer id) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            productoRepository.setConn(conn);
            return productoRepository.porId(id);
        }
    }

    @Override
    public Producto guardar(Producto producto) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            productoRepository.setConn(conn);
            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }
            try {
                productoRepository.guardar(producto);
                conn.commit();
            }catch (SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
            return producto;
        }

    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            productoRepository.setConn(conn);
            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }
            try {
                productoRepository.eliminar(id);
                conn.commit();
            }catch (SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
        }
    }

    @Override
    public List<Categoria> listarCategoria() throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            categoriaRepository.setConn(conn);
            return categoriaRepository.listar();
        }

    }

    @Override
    public Categoria guardarCategoria(Categoria categoria) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            categoriaRepository.setConn(conn);
            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }
            try {
                categoriaRepository.guardar(categoria);
                conn.commit();
            }catch (SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
            return categoria;
        }

    }

    @Override
    public Categoria porIdCategoria(Integer id) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            categoriaRepository.setConn(conn);
            return categoriaRepository.porId(id);
        }

    }

    @Override
    public void eliminarCategoria(Integer id) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            categoriaRepository.setConn(conn);
            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }
            try {
                categoriaRepository.eliminar(id);
                conn.commit();
            }catch (SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
        }
    }

    @Override
    public void guardarProductoConCategoria(Producto producto, Categoria categoria) throws SQLException {
        try(Connection conn = ConexionBaseDatos.getConnection()){
            categoriaRepository.setConn(conn);
            productoRepository.setConn(conn);
            if(conn.getAutoCommit()){
                conn.setAutoCommit(false);
            }
            try {
                Categoria nCategoria = categoriaRepository.guardar(categoria);
                producto.setCategoria(nCategoria);
                productoRepository.guardar(producto);
                conn.commit();
            }catch (SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
        }
    }
}
