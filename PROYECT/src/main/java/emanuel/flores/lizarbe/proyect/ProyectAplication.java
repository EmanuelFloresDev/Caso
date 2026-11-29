package emanuel.flores.lizarbe.proyect;

import emanuel.flores.lizarbe.proyect.view.CasoView;
// Si creas otra vista, impórtala aquí: import emanuel.flores.lizarbe.proyect.view.ClienteView;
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

    // Contenedor base: divide la pantalla en Izquierda (Menú) y Centro (Vistas)
    private BorderPane root;

    @Override
    public void start(Stage stage) {
        root = new BorderPane();

        // Carga el menú fijo a la izquierda y la portada en el centro
        root.setLeft(crearMenuLateral());
        root.setCenter(crearVistaInicio());

        // Configura tamaño, título y muestra la ventana
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("MI SISTEMA - Hackathon"); // <-- Cambia el título según el tema
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearMenuLateral() {
        VBox menu = new VBox(15); // 15px de espacio vertical entre botones
        menu.setPadding(new Insets(25, 15, 25, 15));
        menu.setPrefWidth(210);
        menu.setStyle("-fx-background-color: #1558d6;");

        Label lblTitulo = new Label("MI SISTEMA"); // <-- Cambia el nombre del menú aquí
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        // 1. CREAR BOTONES DEL MENÚ
        Button btnInicio = crearBotonMenu("Inicio");
        Button btnMaestro = crearBotonMenu("Gestión de Productos"); // <-- Cambia el texto según tu tabla
        // Puedes agregar otro botón aquí (ej: Button btnClientes = crearBotonMenu("Clientes");)
        // OJO: Si agregas uno nuevo, también debes crear sus 4 archivos MVC:
        //      Model (Cliente), DAO (ClienteDAO), View (ClienteView) y Controller (ClienteController).

        // 2. DAR ACCIÓN A LOS BOTONES (intercambian solo el centro de la ventana)
        btnInicio.setOnAction(e -> root.setCenter(crearVistaInicio()));
        btnMaestro.setOnAction(e -> root.setCenter(new CasoView()));
        // Si creaste otro botón, enlázalo aquí: btnClientes.setOnAction(e -> root.setCenter(new ClienteView()));

        // 3. AGREGAR LOS BOTONES A LA BARRA LATERAL (si creaste otro, añádelo al final de esta lista)
        menu.getChildren().addAll(lblTitulo, btnInicio, btnMaestro);
        return menu;
    }

    // Molde para no repetir el diseño en cada botón del menú
    private Button crearBotonMenu(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE); // Ocupa todo el ancho del menú
        btn.setPrefHeight(38);
        btn.setStyle("-fx-font-size: 14px; -fx-cursor: hand;");
        return btn;
    }

    // Pantalla de portada al abrir la app o pulsar "Inicio"
    private VBox crearVistaInicio() {
        VBox inicio = new VBox(10);
        inicio.setAlignment(Pos.CENTER);
        inicio.setStyle("-fx-background-color: #f4f4f4;");

        Label lblBienvenida = new Label("Bienvenido al Sistema de Gestión");
        lblBienvenida.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #222;");

        Label lblSubtitulo = new Label("Selecciona una opción en el menú lateral para comenzar.");
        lblSubtitulo.setStyle("-fx-font-size: 14px; -fx-text-fill: #555;");

        inicio.getChildren().addAll(lblBienvenida, lblSubtitulo);
        return inicio;
    }

    // Arranca JavaFX y llama automáticamente al método start()
    public static void main(String[] args) {
        launch(args);
    }
}