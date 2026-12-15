package cl.duoc.aldea;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Clase de inicio: JavaFX crea la ventana y carga la vista principal.
// ENTREGADA EN LA BASE: no necesitas modificarla.
public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("aldea-view.fxml"));
        Parent vista = loader.load();
        Scene escena = new Scene(vista, 1100, 680);
        escena.getStylesheets().add(App.class.getResource("aldea.css").toExternalForm());
        stage.setTitle("MinecrEFT · Contratos de la Aldea");
        stage.setMinWidth(980);
        stage.setMinHeight(620);
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
