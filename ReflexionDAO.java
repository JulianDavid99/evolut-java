import java.sql.*;

public class ReflexionDAO {

    public void insertar(String texto) {
        try {
            Connection conn = Conexion.conectar();

            String sql = "INSERT INTO reflexion (contenido) VALUES (?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, texto); // ⚠️ ESTO TE FALTABA

            ps.executeUpdate();

            System.out.println("Reflexión guardada");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void listar() {
        String sql = "SELECT * FROM reflexion";

        try {
            Connection conn = Conexion.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Contenido: " + rs.getString("contenido"));
                System.out.println("-------------------");
            }

        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }

    public void actualizar(int id, String nuevoTexto) {
        String sql = "UPDATE reflexion SET contenido=? WHERE id=?";

        try {
            Connection conn = Conexion.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nuevoTexto);
            stmt.setInt(2, id);

            stmt.executeUpdate();
            System.out.println("Reflexión actualizada");

        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM reflexion WHERE id=?";

        try {
            Connection conn = Conexion.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            stmt.executeUpdate();
            System.out.println("Reflexión eliminada");

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}