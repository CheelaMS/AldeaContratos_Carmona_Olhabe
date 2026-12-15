// Descriptor de módulo: declara qué módulos usa la app y qué paquetes abre.
module cl.duoc.aldea {
    requires javafx.controls;   // controles de interfaz
    requires javafx.fxml;       // carga de vistas FXML
    requires java.sql;          // JDBC (Connection, PreparedStatement, ResultSet)
    // MISIÓN 1 · agrega aquí el "requires" del driver MySQL (ver guía)
    requires mysql.connector.j;
    // FXML necesita entrar por reflexión al Controller (@FXML privados).
    opens cl.duoc.aldea.controller to javafx.fxml;
    // TableView (PropertyValueFactory) lee los getters del modelo por reflexión.
    opens cl.duoc.aldea.model to javafx.base;

    // Paquete con la clase de inicio App.
    exports cl.duoc.aldea;
}
