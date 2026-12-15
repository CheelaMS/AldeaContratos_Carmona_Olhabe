package cl.duoc.aldea.dao;

import cl.duoc.aldea.config.ConexionBD;
import cl.duoc.aldea.model.Contrato;
import cl.duoc.aldea.model.ContratoConstruccion;
import cl.duoc.aldea.model.ContratoRecoleccion;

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
        String sql = "INSERT INTO contratos (codigo, descripcion, tipo, unidades, recompensa_base, completado) VALUES(?,?,?,?,?,?)";
        if (contrato.getId() != 0){
            sql = "UPDATE contratos SET codigo=?,descripcion=?,tipo=?,unidades=?, recompensa_base=?, completado=? WHERE id=?";
        }
        try(Connection cn = ConexionBD.obtenerConexion(); PreparedStatement ps= cn.prepareStatement(sql)){
            ps.setString (1, contrato.getCodigo());
            ps.setString(2, contrato.getDescripcion());
            ps.setString(3, contrato.getTipo());
            ps.setInt(4, contrato.getUnidades());
            ps.setInt(5,contrato.getRecompensaBase());
            ps.setBoolean(6, contrato.isCompletado());

            if(contrato.getId() !=0){
                ps.setInt(7,contrato.getId());}

            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new PersistenciaException("Error de guardado: no se encontro contrato");
            }

        }catch (SQLException e){
            throw new RuntimeException("Error al guardar: "+ e.getMessage(), e);
        }

        }

    // ⛏ MISIÓN 3 · UPDATE que pone completado = TRUE para ese id, SOLO si estaba pendiente.
    //   Si afecta 0 filas → PersistenciaException("El contrato no existe o ya estaba completado.")
    @Override
    public void completar(int id) {
        String sql= "UPDATE contratos SET completado = TRUE WHERE id = ? AND completado = FALSE";

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(
                     sql)) {


            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("El contrato no existe o ya estaba completado.");
            }

            // Si MySQL falla, propagamos un mensaje hacia el Controller.
        } catch (SQLException e) {
            throw new RuntimeException("Error al completar: " + e.getMessage(), e);
        }
    }

    // ⛏ MISIÓN 3 · Lee las 7 columnas de la fila actual y devuelve
    //   new ContratoRecoleccion(...) o new ContratoConstruccion(...) según la columna "tipo"
    //   (usa el constructor de 6 parámetros). Tipo desconocido → PersistenciaException.
    private Contrato crearDesdeFila(ResultSet rs) throws SQLException {

        String tipo = rs.getString("tipo");
        int id = rs.getInt("id");
        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int unidades = rs.getInt("unidades");
        int recompensaBase = rs.getInt("recompensa_base");
        boolean completado = rs.getBoolean("completado");

        if (tipo.equals("CONSTRUCCION")){
            return new ContratoConstruccion(id,codigo,descripcion,unidades,recompensaBase,completado);
        }else if(tipo.equals("RECOLECCION")){
            return new ContratoRecoleccion(id,codigo,descripcion,unidades,recompensaBase,completado);
        }else{
            throw new PersistenciaException("Tipo desconocido: " + tipo);
        }



    }


}
