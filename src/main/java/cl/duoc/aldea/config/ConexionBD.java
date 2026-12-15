package cl.duoc.aldea.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Única clase que conoce los datos de conexión a MySQL.
// ENTREGADA EN LA BASE · revisa los valores según tu laboratorio:
//   XAMPP   → MariaDB en localhost:3306, usuario root, sin contraseña.
//   Laragon → MySQL   en localhost:3306, usuario root, sin contraseña.
// Si tu servidor usa otro puerto o clave, cambia SOLO estas constantes.
public final class ConexionBD {

    private static final String HOST = "localhost";
    private static final int PUERTO = 3306;
    private static final String BASE_DATOS = "aldea_eft";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    // Clase de utilidades: no se crean objetos ConexionBD.
    private ConexionBD() {
    }

    // Abre una conexión nueva. Quien la pide debe cerrarla (try-with-resources).
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    // Cierra un recurso JDBC sin lanzar errores (útil si no usas try-with-resources).
    public static void cerrar(AutoCloseable recurso) {
        if (recurso == null) {
            return;
        }
        try {
            recurso.close();
        } catch (Exception e) {
            System.err.println("No se pudo cerrar el recurso: " + e.getMessage());
        }
    }

    // Texto para mostrar a qué base se intenta conectar (sin la clave).
    public static String descripcion() {
        return USUARIO + "@" + HOST + ":" + PUERTO + "/" + BASE_DATOS;
    }
}
