import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/evolut",
                    "root",
                    "3134553"
            );
            System.out.println("Conectado correctamente");
            return conn;
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
    }
}