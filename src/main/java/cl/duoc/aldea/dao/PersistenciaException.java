package cl.duoc.aldea.dao;

// Excepción específica de la capa de datos: el Controller la captura y muestra su mensaje.
// ENTREGADA EN LA BASE.
public class PersistenciaException extends RuntimeException {

    public PersistenciaException(String mensaje) {
        super(mensaje);
    }

    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
