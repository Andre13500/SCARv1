import config.Conexion;
import java.sql.Connection;

public class App {
    public static void main(String[] args) {
        Connection con = Conexion.obtenerConexion();
        if (con != null) {
            System.out.println("¡Todo listo!");
        } else {
            System.out.println("Algo salió mal, revisa los datos.");
        }
    }
}