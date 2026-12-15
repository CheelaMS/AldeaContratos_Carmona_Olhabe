package cl.duoc.aldea.config;

import java.sql.Connection;
import java.sql.SQLException;

// MISIÓN 1 · Ejecuta este main (clic derecho → Run) para comprobar la conexión.
// ENTREGADA EN LA BASE: no necesitas modificarla.
public class PruebaConexion {

    public static void main(String[] args) {
        System.out.println("Probando conexión con " + ConexionBD.descripcion() + " ...");
        try (Connection cn = ConexionBD.obtenerConexion()) {
            System.out.println("✔ Portal abierto: conectado a la base '" + cn.getCatalog() + "'.");
        } catch (SQLException e) {
            System.out.println("✘ Sin conexión: " + e.getMessage());
            System.out.println("  • 'No suitable driver'          → falta el conector en pom.xml o el requires en module-info.");
            System.out.println("  • 'Communications link failure' → MySQL apagado en XAMPP/Laragon.");
            System.out.println("  • 'Unknown database'            → ejecuta scripts/aldea_eft.sql.");
            System.out.println("  • 'Access denied'               → revisa usuario/clave en ConexionBD.");
        }
    }
}
