package cl.duoc.aldea.model;

// Recolección: el jugador reúne recursos.
// ✔ ENTREGADO: constructor completo y getTipo().
// ⛏ MISIÓN 2: agrega el constructor sobrecargado y la regla de calcularRecompensa().
public class ContratoRecoleccion extends Contrato {

    public static final String TIPO = "RECOLECCION";
    public static final int TAMANO_STACK = 64;

    // Contrato leído desde MySQL (lo usará el DAO en la MISIÓN 3).
    public ContratoRecoleccion(int id, String codigo, String descripcion, int unidades,
                               int recompensaBase, boolean completado) {
        super(id, codigo, descripcion, unidades, recompensaBase, completado);
    }

    // ⛏ MISIÓN 2 · Constructor sobrecargado para contratos NUEVOS:
    //   (String codigo, String descripcion, int unidades, int recompensaBase)
    //   Debe llamar al constructor de 4 parámetros de la clase padre.

    @Override
    public String getTipo() {
        return TIPO;
    }

    // ⛏ MISIÓN 2 · Regla: recompensa base + 1 esmeralda por cada stack COMPLETO de 64 unidades.
    @Override
    public int calcularRecompensa() {
        return 0; // PROVISIONAL: reemplaza por la regla de Recolección.
    }
}
