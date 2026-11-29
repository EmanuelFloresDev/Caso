package emanuel.flores.lizarbe.proyect.view;

import emanuel.flores.lizarbe.proyect.controller.CasoController;
import emanuel.flores.lizarbe.proyect.model.Caso;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

// Vista: hereda de VBox para apilar los elementos de arriba hacia abajo automáticamente
public class CasoView extends VBox {

    // Controles 'public' para que el Controller pueda leer sus valores y asignarles eventos
    public TextField txtProducto = new TextField();
    public TextField txtPrecio = new TextField();
    public ComboBox<String> cbCategoria = new ComboBox<>();
    public RadioButton rbNacional = new RadioButton("Nacional");
    public RadioButton rbExtranjero = new RadioButton("Extranjero");
    public ToggleGroup grupoProveedor = new ToggleGroup(); // Agrupa los radios para que solo se marque uno

    // Botones del CRUD
    public Button btnRegistrar = new Button("Registrar");
    public Button btnModificar = new Button("Modificar");
    public Button btnEliminar = new Button("Eliminar");
    public Button btnLimpiar = new Button("Limpiar");

    // Tabla tipada con la clase modelo <Caso>
    public TableView<Caso> tabla = new TableView<>();

    public CasoView() {
        setSpacing(12);                 // 12px de separación vertical entre filas
        setPadding(new Insets(25));     // Margen interno de 25px en los 4 lados
        setStyle("-fx-background-color: #ffffff;");

        Label lblTitulo = new Label("REGISTRO DE PRODUCTOS");
        lblTitulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        // 1. Configurar TextFields (texto guía tenue cuando están vacíos)
        txtProducto.setPromptText("Nombre del producto");
        txtPrecio.setPromptText("Precio (ej: 5.50)");

        // 2. Configurar ComboBox (opciones desplegables)
        cbCategoria.getItems().addAll("Electrónico", "Limpieza", "Ropa");
        cbCategoria.setPromptText("Seleccione categoría");
        cbCategoria.setMaxWidth(Double.MAX_VALUE); // Estira el combo al ancho de la pantalla

        // 3. Configurar RadioButtons (enlazados al mismo ToggleGroup + fila horizontal HBox)
        rbNacional.setToggleGroup(grupoProveedor);
        rbExtranjero.setToggleGroup(grupoProveedor);
        rbExtranjero.setSelected(true); // Opción marcada por defecto
        HBox boxRadios = new HBox(15, new Label("Proveedor:"), rbExtranjero, rbNacional);

        // Fila horizontal para los 4 botones del CRUD
        HBox boxBotones = new HBox(10, btnRegistrar, btnModificar, btnEliminar, btnLimpiar);

        // 4. Configurar columnas del TableView
        // OJO: el texto en PropertyValueFactory<>("...") debe ser idéntico al nombre del atributo en Caso.java
        TableColumn<Caso, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Caso, String> colProducto = new TableColumn<>("Nombre del Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));

        TableColumn<Caso, Double> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        TableColumn<Caso, String> colCategoria = new TableColumn<>("Categoría");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        TableColumn<Caso, String> colProveedor = new TableColumn<>("Proveedor");
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));

        // Agrega todas las columnas a la tabla y ajusta su ancho automáticamente
        tabla.getColumns().addAll(colId, colProducto, colPrecio, colCategoria, colProveedor);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // 5. Dibuja todos los controles en pantalla en orden vertical
        getChildren().addAll(lblTitulo, txtProducto, txtPrecio, cbCategoria, boxRadios, boxBotones, tabla);

        // 6. Enlaza esta View con su Controller para activar los eventos y cargar datos
        new CasoController(this);
    }
}