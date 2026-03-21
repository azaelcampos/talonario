package TalonarioConsola.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    private final String user = "user02";
    private final String password = "Aguila24@";
    // Agregamos parámetros de compatibilidad para Docker/MySQL 8
    private final String url = "jdbc:mysql://localhost:3306/facturacion_ra?allowPublicKeyRetrieval=true&useSSL=false";
    private final String driver = "com.mysql.cj.jdbc.Driver";
    private Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(this.url, this.user, this.password);
            System.out.println("✅ Conexión exitosa a la base de datos: facturacion_ra");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
        }
        return con;
    }

    public void close() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}