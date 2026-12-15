package cl.duoc.aldea.dao;

import cl.duoc.aldea.config.ConexionBD;
import cl.duoc.aldea.model.Contrato;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Implementación concreta del DAO sobre MySQL/MariaDB.
// ✔ ENTREGADO: listar() como EJEMPLO MODELO (try-with-resources + PreparedStatement + ciclo).
// ⛏ MISIÓN 3: crearDesdeFila(), guardar() y completar(), siguiendo el mismo estilo.
//   Reglas: solo "?" (nunca concatenar valores), try-with-resources, revisar filas afectadas,
//   y transformar SQLException en PersistenciaException con un mensaje claro.
public class ContratoMySQLDAO implements ContratoDAO {

    private static final String SQL_LISTAR =
            "SELECT id, codigo, descripcion, tipo, unidades, recompensa_base, completado "
            + "FROM contratos ORDER BY id";

    // ✔ EJEMPLO ENTREGADO: lee todas las filas y crea un objeto por fila.
    @Override
    public List<Contrato> listar() {
        List<Contrato> contratos = new ArrayList<>();
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                contratos.add(crearDesdeFila(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar contratos: " + e.getMessage(), e);
        }
        return contratos;
    }

    // ⛏ MISIÓN 3 · INSERT de 6 columnas (codigo, descripcion, tipo, unidades, recompensa_base, completado)
    //   con 6 marcadores "?". Asigna cada "?" en orden y verifica que executeUpdate() devuelva 1.
    @Override
    public void guardar(Contrato contrato) {
        throw new UnsupportedOperationException("MISIÓN 3 pendiente: ContratoMySQLDAO.guardar()");
    }

    // ⛏ MISIÓN 3 · UPDATE que pone completado = TRUE para ese id, SOLO si estaba pendiente.
    //   Si afecta 0 filas → PersistenciaException("El contrato no existe o ya estaba completado.")
    @Override
    public void completar(int id) {
        throw new UnsupportedOperationException("MISIÓN 3 pendiente: ContratoMySQLDAO.completar()");
    }

    // ⛏ MISIÓN 3 · Lee las 7 columnas de la fila actual y devuelve
    //   new ContratoRecoleccion(...) o new ContratoConstruccion(...) según la columna "tipo"
    //   (usa el constructor de 6 parámetros). Tipo desconocido → PersistenciaException.
    private Contrato crearDesdeFila(ResultSet rs) throws SQLException {
        throw new UnsupportedOperationException("MISIÓN 3 pendiente: crearDesdeFila()");
    }
}
