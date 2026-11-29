package emanuel.flores.lizarbe.proyect.view;

import emanuel.flores.lizarbe.proyect.controller.CasoController;
import emanuel.flores.lizarbe.proyect.model.Caso;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CasoView extends VBox {

    // Controles públicos para que el Controller los lea y manipule fácilmente
    public TextField txtProducto = new TextField();
    public ComboBox<String> cbCategoria = new ComboBox<>();
    public RadioButton rbAlta = new RadioButton("Nacional");
    public RadioButton rbNormal = new RadioButton("Extranjero");
    public ToggleGroup grupoProveedor = new ToggleGroup();

    public Button btnRegistrar = new Button("Registrar");
    public Button btnModificar = new Button("Modificar");
    public Button btnEliminar = new Button("Eliminar");
    public Button btnLimpiar = new Button("Limpiar");

    public TableView<Caso> tabla = new TableView<>();

    public CasoView() {
        setSpacing(12);
        setPadding(new Insets(25));
        setStyle("-fx-background-color: #f4f4f4;");

        Label lblTitulo = new Label("REGISTRO DE PRODUCTOS");
        lblTitulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        // 1. TextField
        txtProducto.setPromptText("Nombre del producto");

        // 2. ComboBox
        cbCategoria.getItems().addAll("Electrónico", "Limpieza", "Ropa");
        cbCategoria.setPromptText("Seleccione categoría");
        cbCategoria.setMaxWidth(Double.MAX_VALUE);

        // 3. RadioButton (agrupados para elegir solo uno)
        rbAlta.setToggleGroup(grupoProveedor);
        rbNormal.setToggleGroup(grupoProveedor);
        rbNormal.setSelected(true);
        HBox boxRadios = new HBox(15, new Label("Proveedor:"), rbNormal, rbAlta);

        // Botones del CRUD
        HBox boxBotones = new HBox(10, btnRegistrar, btnModificar, btnEliminar, btnLimpiar);

        // Configurar columnas del TableView (el texto debe coincidir con los atributos de Caso.java)
        TableColumn<Caso, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Caso, String> colProducto = new TableColumn<>("Nombre del Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));

        TableColumn<Caso, String> colCategoria = new TableColumn<>("Categoría");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        TableColumn<Caso, String> colProveedor = new TableColumn<>("Proveedor");
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));

        tabla.getColumns().addAll(colId, colProducto, colCategoria, colProveedor);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        getChildren().addAll(lblTitulo, txtProducto, cbCategoria, boxRadios, boxBotones, tabla);

        // Enlazar esta vista con su controlador
        new CasoController(this);
    }
}