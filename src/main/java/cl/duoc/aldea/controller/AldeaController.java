package cl.duoc.aldea.controller;

import cl.duoc.aldea.dao.ContratoMySQLDAO;
import cl.duoc.aldea.dao.PersistenciaException;
import cl.duoc.aldea.model.Contrato;
import cl.duoc.aldea.model.ContratoConstruccion;
import cl.duoc.aldea.model.ContratoRecoleccion;
import cl.duoc.aldea.repository.ContratoRepository;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

// Controller de la vista aldea-view.fxml: atiende eventos y habla SOLO con el Repository.
// ✔ ENTREGADO: atributos @FXML, columnas, filtro dinámico, limpiar(), resumen y mensajes.
// ⛏ MISIÓN 5: termina registrar(), escribe crearContrato() y completar().
public class AldeaController {

    @FXML private ComboBox<String> tipo;
    @FXML private TextField codigo;
    @FXML private TextField descripcion;
    @FXML private TextField unidades;
    @FXML private TextField recompensaBase;
    @FXML private TextField filtro;
    @FXML private TableView<Contrato> tabla;
    @FXML private TableColumn<Contrato, String> colCodigo;
    @FXML private TableColumn<Contrato, String> colDescripcion;
    @FXML private TableColumn<Contrato, String> colTipo;
    @FXML private TableColumn<Contrato, Integer> colUnidades;
    @FXML private TableColumn<Contrato, Integer> colRecompensa;
    @FXML private TableColumn<Contrato, String> colEstado;
    @FXML private Label mensaje;
    @FXML private Label resumen;

    private final ContratoRepository repositorio = new ContratoRepository(new ContratoMySQLDAO());
    private FilteredList<Contrato> filtrados;

    @FXML
    private void initialize() {
        tipo.getItems().addAll(ContratoRecoleccion.TIPO, ContratoConstruccion.TIPO);

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colUnidades.setCellValueFactory(new PropertyValueFactory<>("unidades"));
        colRecompensa.setCellValueFactory(new PropertyValueFactory<>("recompensa"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tabla.setPlaceholder(new Label("Aún no hay contratos. ¡Registra el primero!"));
        tabla.setRowFactory(t -> new TableRow<>() {
            @Override
            protected void updateItem(Contrato c, boolean vacio) {
                super.updateItem(c, vacio);
                getStyleClass().remove("fila-completada");
                if (!vacio && c != null && c.isCompletado()) {
                    getStyleClass().add("fila-completada");
                }
            }
        });

        // Filtro dinámico: la tabla muestra una vista filtrada de la colección observable.
        filtrados = new FilteredList<>(repositorio.getContratos(), c -> true);
        tabla.setItems(filtrados);
        filtro.textProperty().addListener((obs, anterior, texto) -> aplicarFiltro(texto));

        try {
            repositorio.cargar();
            mostrarInfo("Conectado a la aldea. Contratos cargados: " + repositorio.getContratos().size() + ".");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        } catch (UnsupportedOperationException e) {
            mostrarInfo(e.getMessage() + " · Sigue la guía MinecrEFT.");   // PROVISIONAL
        }
        actualizarResumen();
    }

    private void aplicarFiltro(String texto) {
        String criterio = texto == null ? "" : texto.trim().toLowerCase();
        filtrados.setPredicate(c -> criterio.isEmpty()
                || c.getCodigo().toLowerCase().contains(criterio)
                || c.getDescripcion().toLowerCase().contains(criterio)
                || c.getTipo().toLowerCase().contains(criterio));
    }

    // Botón "Registrar".
    @FXML
    private void registrar() {
        // ✔ EJEMPLO ENTREGADO: validaciones del formulario.
        if (tipo.getValue() == null) {
            mostrarError("Selecciona el tipo de contrato.");
            return;
        }
        if (codigo.getText().isBlank() || descripcion.getText().isBlank()) {
            mostrarError("Código y descripción son obligatorios.");
            return;
        }
        // ⛏ MISIÓN 5 · Completa aquí (ver la guía, paso a paso):
        String tipoElegido = tipo.getSelectionModel().getSelectedItem();
        String cod= codigo.getText();
        String desc=descripcion.getText();


        try {
            //     1) convierte unidades y recompensaBase con Integer.parseInt(... .trim())
            int u =Integer.parseInt(unidades.getText().trim());
            int b=Integer.parseInt(recompensaBase.getText().trim());




        //     2) crea el contrato con crearContrato(...)
            Contrato nuevo = crearContrato(tipoElegido,cod,desc,u,b);
            //     3) repositorio.registrar(nuevo);  limpiar();
            repositorio.registrar(nuevo);
            limpiar();
            //     4) mostrarExito("Contrato " + código + " registrado. Al completarlo paga " + esmeraldas + " esmeraldas.");
            mostrarExito("Contrato " + nuevo.getCodigo() + " registrado. Al completarlo paga " + nuevo.calcularRecompensa() + " esmeraldas.");



        } catch (NumberFormatException e){
            mostrarError("Unidades y recompensa base deben ser números enteros.");
        }
        catch (IllegalArgumentException e) {
            mostrarError("Error:" +e.getMessage());}
        catch (PersistenciaException e)
        {mostrarError(e.getMessage());}
        actualizarResumen();





    }

    // ⛏ MISIÓN 5 · Si el tipo es RECOLECCION devuelve un ContratoRecoleccion; si no, un ContratoConstruccion.
    //   Usa el constructor de 4 parámetros que hiciste en la Misión 2.
    private Contrato crearContrato(String tipoElegido, String cod, String desc, int u, int b) {

        if (tipoElegido.equals(ContratoRecoleccion.TIPO)){
            return new ContratoRecoleccion(cod, desc, u, b);
        }else{
            return new ContratoConstruccion(cod,desc, u, b);
        }
    }

    // ⛏ MISIÓN 5 · Botón "Completar contrato" (lo agregas al FXML).
    //   Sin selección → mostrarError("Selecciona un contrato de la tabla.") y return.
    //   Con selección → repositorio.completar(seleccionado) y
    //                   mostrarExito("¡Contrato " + código + " completado! +" + esmeraldas + " esmeraldas.")
    //   Captura IllegalStateException y PersistenciaException. Al final: actualizarResumen().
    @FXML
    private void completar() {
        Contrato sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null){
            mostrarError("Selecciona un contrato de la tabla.");
            return;
        }
        try {
            repositorio.completar(sel);
            mostrarExito("Contrato Completado");
        }catch (IllegalArgumentException e) {
            mostrarError("Error:" + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());}
        actualizarResumen();

    }

    @FXML
    private void limpiar() {
        tipo.setValue(null);
        codigo.clear();
        descripcion.clear();
        unidades.clear();
        recompensaBase.clear();
        tabla.getSelectionModel().clearSelection();
    }

    private void actualizarResumen() {
        resumen.setText("Contratos: " + repositorio.getContratos().size()
                + "   ·   Pendientes: " + repositorio.contarPendientes()
                + "   ·   Esmeraldas ganadas: " + repositorio.totalEsmeraldasGanadas()
                + "   ·   Por ganar: " + repositorio.totalEsmeraldasPorGanar());
    }

    private void mostrarError(String texto) { mostrar(texto, "msg-error"); }
    private void mostrarExito(String texto) { mostrar(texto, "msg-ok"); }
    private void mostrarInfo(String texto) { mostrar(texto, "msg-info"); }

    private void mostrar(String texto, String estilo) {
        mensaje.setText(texto);
        mensaje.getStyleClass().removeAll("msg-error", "msg-ok", "msg-info");
        mensaje.getStyleClass().add(estilo);
    }
}
