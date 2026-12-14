package org.jeruiz.jdbc.aprendizaje.closejdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Nueva conexión, porque si no devuelve una connection que ya está cerrada
public class ConexionBaseDatos {
    private static String url = "jdbc:mysql://localhost:3306/java_curso";
    private static String username = "root";
    private static String password = "sasa";

    public static Connection getInstance() throws SQLException {
        return DriverManager.getConnection(url,username,password); // Pide siempre una nueva
    }


}
