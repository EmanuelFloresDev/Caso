package emanuel.flores.lizarbe.proyect.view;

import emanuel.flores.lizarbe.proyect.controller.CasoController;
import emanuel.flores.lizarbe.proyect.model.Caso;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CasoView extends VBox {

    public TextField txtProducto = new TextField();
    public TextField txtPrecio = new TextField(); // <-- 1. Campo para el precio
    public ComboBox<String> cbCategoria = new ComboBox<>();
    public RadioButton rbNacional = new RadioButton("Nacional");
    public RadioButton rbExtranjero = new RadioButton("Extranjero");
    public ToggleGroup grupoProveedor = new ToggleGroup();

    public Button btnRegistrar = new Button("Registrar");
    public Button btnModificar = new Button("Modificar");
    public Button btnEliminar = new Button("Eliminar");
    public Button btnLimpiar = new Button("Limpiar");

    public TableView<Caso> tabla = new TableView<>();

    public CasoView() {
        setSpacing(12);
        setPadding(new Insets(25));
        setStyle("-fx-background-color: #ffffff;");

        Label lblTitulo = new Label("REGISTRO DE PRODUCTOS");
        lblTitulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        // 1. TextFields
        txtProducto.setPromptText("Nombre del producto");
        txtPrecio.setPromptText("Precio (ej: 5.50)"); // <-- Placeholder

        // 2. ComboBox
        cbCategoria.getItems().addAll("Electrónico", "Limpieza", "Ropa");
        cbCategoria.setPromptText("Seleccione categoría");
        cbCategoria.setMaxWidth(Double.MAX_VALUE);

        // 3. RadioButton
        rbNacional.setToggleGroup(grupoProveedor);
        rbExtranjero.setToggleGroup(grupoProveedor);
        rbExtranjero.setSelected(true);
        HBox boxRadios = new HBox(15, new Label("Proveedor:"), rbExtranjero, rbNacional);

        HBox boxBotones = new HBox(10, btnRegistrar, btnModificar, btnEliminar, btnLimpiar);

        // Columnas del TableView
        TableColumn<Caso, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Caso, String> colProducto = new TableColumn<>("Nombre del Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));

        TableColumn<Caso, Double> colPrecio = new TableColumn<>("Precio"); // <-- Tipo Double
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        TableColumn<Caso, String> colCategoria = new TableColumn<>("Categoría");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        TableColumn<Caso, String> colProveedor = new TableColumn<>("Proveedor");
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));

        // <-- 2. Faltaba agregar colPrecio aquí
        tabla.getColumns().addAll(colId, colProducto, colPrecio, colCategoria, colProveedor);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // <-- 3. Faltaba agregar txtPrecio aquí
        getChildren().addAll(lblTitulo, txtProducto, txtPrecio, cbCategoria, boxRadios, boxBotones, tabla);

        new CasoController(this);
    }
}