package org.jeruiz.jdbc.transacciones.pool.repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {
    List<T> listar() throws SQLException;
    T porId(int id) throws SQLException;
    T guardar(T t) throws SQLException;
    void eliminar(int id) throws SQLException;
    void setConn(Connection conn);
}
