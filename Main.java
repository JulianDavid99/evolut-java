
public class Main {
    public static void main(String[] args) {

        ReflexionDAO dao = new ReflexionDAO();

        // INSERTAR
        dao.insertar("Reflexión de prueba");

        // LISTAR
        dao.listar();

        // ACTUALIZAR (usa un ID que exista)
        dao.actualizar(1, "Texto actualizado desde Java");

        // ELIMINAR (usa un ID que exista)
        dao.eliminar(1);

        // LISTAR OTRA VEZ para ver cambios
        dao.listar();
    }
}