package emanuel.flores.lizarbe.proyect;

import emanuel.flores.lizarbe.proyect.view.CasoView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProyectAplication extends Application {

    // Contenedor accesible desde toda la clase para cambiar la vista central dinámicamente
    private BorderPane root;

    /*** Punto de entrada gráfico de JavaFX (se ejecuta automáticamente tras llamar a launch()).*/
    @Override
    public void start(Stage stage) {
        root = new BorderPane();

        // Armamos la distribución inicial: menú fijo a la izquierda y bienvenida al centro
        root.setLeft(crearMenuLateral());
        root.setCenter(crearVistaInicio());

        // Creamos la escena (contenido + dimensiones) y la montamos en la ventana (Stage)
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("MI SISTEMA - Hackathon"); // Cambiar según el caso asignado
        stage.setScene(scene);
        stage.show();
    }

    /*** Construye el panel lateral izquierdo (sidebar) con el título y los botones de navegación.*/
    private VBox crearMenuLateral() {
        VBox menu = new VBox(15); // 15px de separación vertical entre elementos
        menu.setPadding(new Insets(25, 15, 25, 15)); // Márgenes internos: arriba, derecha, abajo, izquierda
        menu.setPrefWidth(210);
        menu.setStyle("-fx-background-color: #1558d6;");

        Label lblTitulo = new Label("MI SISTEMA");
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        // Botones del menú (en la hackatón solo cambias el texto del botón maestro)
        Button btnInicio = crearBotonMenu("Inicio");
        Button btnMaestro = crearBotonMenu("Gestión de Productos");

        // Navegación: al hacer clic, reemplazamos únicamente el panel central del BorderPane
        btnInicio.setOnAction(e -> root.setCenter(crearVistaInicio()));
        btnMaestro.setOnAction(e -> root.setCenter(new CasoView())); // CasoView debe extender de VBox

        menu.getChildren().addAll(lblTitulo, btnInicio, btnMaestro);
        return menu;
    }

    /*** Método auxiliar para evitar repetir estilos en cada botón del menú lateral.*/
    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE); // Estira el botón al 100% del ancho del menú
        btn.setPrefHeight(38);
        btn.setStyle("-fx-font-size: 14px; -fx-cursor: hand;");
        return btn;
    }

    /*** Construye la pantalla de bienvenida que se muestra al iniciar o al pulsar "Inicio".*/
    private VBox crearVistaInicio() {
        VBox inicio = new VBox(10);
        inicio.setAlignment(Pos.CENTER); // Centra el contenido vertical y horizontalmente
        inicio.setStyle("-fx-background-color: #f4f4f4;");

        Label lblBienvenida = new Label("Bienvenido al Sistema de Gestión");
        lblBienvenida.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #222;");

        Label lblSubtitulo = new Label("Selecciona una opción en el menú lateral para comenzar.");
        lblSubtitulo.setStyle("-fx-font-size: 14px; -fx-text-fill: #555;");

        inicio.getChildren().addAll(lblBienvenida, lblSubtitulo);
        return inicio;
    }


    /** Método main estándar de Java; launch() inicializa el entorno JavaFX y llama a start().*/
    public static void main(String[] args) {
        launch(args);
    }
}