package cl.duoc.aldea.repository;

import cl.duoc.aldea.dao.ContratoDAO;
import cl.duoc.aldea.model.Contrato;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// Repository: centraliza las operaciones sobre la colección de contratos.
// El Controller SOLO habla con esta clase; esta clase habla con el DAO (la interfaz).
// ✔ ENTREGADO: colección, cargar(), existeCodigo(), contarPendientes(), totalEsmeraldasPorGanar().
// ⛏ MISIÓN 4: registrar(), completar() y totalEsmeraldasGanadas().
public class ContratoRepository {

    private final ContratoDAO dao;
    private final ObservableList<Contrato> contratos = FXCollections.observableArrayList();

    public ContratoRepository(ContratoDAO dao) {
        this.dao = dao;
    }

    public ObservableList<Contrato> getContratos() {
        return contratos;
    }

    // Recarga la colección observable desde la base de datos.
    public void cargar() {
        contratos.setAll(dao.listar());
    }

    // ¿Ya hay un contrato con ese código? (ignora mayúsculas y espacios)
    public boolean existeCodigo(String codigo) {
        for (Contrato c : contratos) {
            if (c.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return true;
            }
        }
        return false;
    }

    // ⛏ MISIÓN 4 · Si existeCodigo(...) → IllegalArgumentException("Ya existe un contrato con el código <CÓDIGO>.")
    //   Si no: dao.guardar(contrato) y después cargar().
    public void registrar(Contrato contrato){
        if (existeCodigo(contrato.getCodigo())){
            throw new IllegalArgumentException("Ya existe un contrato con el código " + contrato.getCodigo() + ".");
        }else{
            dao.guardar(contrato);
            cargar();
        }
    }

    // ⛏ MISIÓN 4 · En este orden: contrato.marcarCompletado(); dao.completar(id); y SIEMPRE cargar() (en un finally).
    public void completar(Contrato contrato) {
        try {
            contrato.marcarCompletado();
            dao.completar(contrato.getId());

        } finally{cargar();}
    }

    // Cuenta los contratos pendientes (ejemplo de ciclo + condicional).
    public int contarPendientes() {
        int pendientes = 0;
        for (Contrato c : contratos) {
            if (!c.isCompletado()) {
                pendientes++;
            }
        }
        return pendientes;
    }

    // ✔ EJEMPLO ENTREGADO de polimorfismo: cada contrato usa SU propia regla.
    public int totalEsmeraldasPorGanar() {
        int total = 0;
        for (Contrato c : contratos) {
            if (!c.isCompletado()) {
                total += c.calcularRecompensa();
            }
        }
        return total;
    }

    // ⛏ MISIÓN 4 · Igual que totalEsmeraldasPorGanar(), pero sumando los COMPLETADOS.
    public int totalEsmeraldasGanadas() {
        int total = 0;
        for (Contrato c : contratos) {
            if (c.isCompletado()) {
                total += c.calcularRecompensa();
            }
        }
        return total;
    }
}
