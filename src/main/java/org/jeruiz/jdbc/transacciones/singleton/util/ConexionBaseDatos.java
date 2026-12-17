package org.jeruiz.jdbc.transacciones.singleton.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Unica clase para conectarse a la base de datos
public class ConexionBaseDatos {
    private static String url = "jdbc:mysql://localhost:3306/java_curso";
    private static String username = "root";
    private static String password = "sasa";

    private static Connection connection; // Singleton... Atributo de conexión

    public static Connection getInstance() throws SQLException {
        if(connection == null){
            connection = DriverManager.getConnection(url,username,password);
        }
        return connection;
    }


}
