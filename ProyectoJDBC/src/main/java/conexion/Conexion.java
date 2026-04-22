package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/taller_jdbc",
                    "root",
                    "1234"
            );

            System.out.println("Conectado a la base de datos");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}