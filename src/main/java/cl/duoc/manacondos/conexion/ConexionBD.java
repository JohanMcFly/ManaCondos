package cl.duoc.manacondos.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/condominio";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection obtenerConexion() throws SQLException
    { return
            DriverManager.getConnection(URL,USUARIO,CLAVE);


    }

    public static void cerrarConexion(Connection conn){
        if (conn !=null){
            try {
                conn.close();

            }catch (SQLException e){
                System.out.println("Error al cerrar la conexion"+ e.getMessage());
        }
        }
    }

}
