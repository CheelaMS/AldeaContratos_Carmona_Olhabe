package cl.duoc.aldea.dao;

import cl.duoc.aldea.model.Contrato;
import java.util.List;

// Contrato del acceso a datos: QUÉ operaciones existen, no CÓMO se hacen.
// ENTREGADA EN LA BASE: no cambies estas firmas.
public interface ContratoDAO {

    // Devuelve todos los contratos guardados, cada uno como su subclase real.
    List<Contrato> listar();

    // Inserta un contrato nuevo (id 0). Si el código ya existe, lanza PersistenciaException.
    void guardar(Contrato contrato);

    // Marca como completado el contrato con ese id (solo si estaba pendiente).
    void completar(int id);
}
