package emanuel.flores.lizarbe.proyect.controller;

import emanuel.flores.lizarbe.proyect.model.Caso;
import emanuel.flores.lizarbe.proyect.model.CasoDAO;
import emanuel.flores.lizarbe.proyect.view.CasoView;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

// Controlador: conecta los botones de la View con las consultas SQL del DAO
public class CasoController {

    private final CasoView view;
    private final CasoDAO dao = new CasoDAO();
    private int idSeleccionado = 0; // Guarda el ID de la fila seleccionada en la tabla (0 = ninguna)

    public CasoController(CasoView view) {
        this.view = view;
        cargarTabla();        // Llena la tabla apenas abre la vista
        configurarEventos();  // Activa los clics de botones y selección de tabla
    }

    private void configurarEventos() {
        // 1. CLIC EN LA TABLA: pasa los datos de la fila seleccionada hacia los campos del formulario
        view.tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                view.txtProducto.setText(seleccionado.getProducto());
                view.txtPrecio.setText(String.valueOf(seleccionado.getPrecio())); // Convierte double a String
                view.cbCategoria.setValue(seleccionado.getCategoria());

                // Marca el RadioButton según el valor guardado en MySQL
                if ("Nacional".equals(seleccionado.getProveedor())) {
                    view.rbNacional.setSelected(true);
                } else {
                    view.rbExtranjero.setSelected(true);
                }
            }
        });

        // 2. BOTÓN REGISTRAR: valida campos -> arma el objeto -> inserta en BD -> refresca tabla
        view.btnRegistrar.setOnAction(e -> {
            if (!validarCampos()) return; // Si falta algo, frena aquí y muestra alerta

            Caso c = obtenerDatosFormulario();
            dao.insertar(c);
            cargarTabla();
            limpiar();
        });

        // 3. BOTÓN MODIFICAR: exige fila seleccionada -> valida campos -> actualiza por ID
        view.btnModificar.setOnAction(e -> {
            if (idSeleccionado == 0) {
                mostrarAlerta("Seleccione un registro de la tabla para modificar.");
                return;
            }
            if (!validarCampos()) return;

            Caso c = obtenerDatosFormulario();
            c.setId(idSeleccionado); // Asigna el ID de la fila que estamos editando
            dao.actualizar(c);
            cargarTabla();
            limpiar();
        });

        // 4. BOTÓN ELIMINAR: exige fila seleccionada -> cambia estado a 'I' en MySQL
        view.btnEliminar.setOnAction(e -> {
            if (idSeleccionado == 0) {
                mostrarAlerta("Seleccione un registro de la tabla para eliminar.");
                return;
            }
            dao.eliminarLogico(idSeleccionado);
            cargarTabla();
            limpiar();
        });

        // 5. BOTÓN LIMPIAR: resetea el formulario y quita la selección de la tabla
        view.btnLimpiar.setOnAction(e -> limpiar());
    }

    // Valida que no haya campos vacíos ni texto donde van números
    private boolean validarCampos() {
        // TextField de texto: trim() evita que pasen puros espacios en blanco
        if (view.txtProducto.getText() == null || view.txtProducto.getText().trim().isEmpty()) {
            mostrarAlerta("El campo Producto está vacío.");
            return false;
        }

        // TextField numérico: verifica vacío y luego intenta convertir a Double
        if (view.txtPrecio.getText() == null || view.txtPrecio.getText().trim().isEmpty()) {
            mostrarAlerta("El campo Precio está vacío.");
            return false;
        }
        try {
            Double.parseDouble(view.txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta("El Precio debe ser un número válido (ej: 5.50).");
            return false;
        }

        // ComboBox: verifica que haya una opción elegida
        if (view.cbCategoria.getValue() == null) {
            mostrarAlerta("Debe seleccionar una Categoría.");
            return false;
        }

        // RadioButton (ToggleGroup): verifica que haya uno marcado
        if (view.grupoProveedor.getSelectedToggle() == null) {
            mostrarAlerta("Debe seleccionar un Proveedor.");
            return false;
        }

        return true; // Todo correcto
    }

    // Ventana emergente estándar de advertencia en JavaFX
    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Campos incompletos");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    // Lee lo que escribió/eligió el usuario en la View y lo empaqueta en un objeto Caso
    private Caso obtenerDatosFormulario() {
        Caso c = new Caso();
        c.setProducto(view.txtProducto.getText().trim());
        c.setPrecio(Double.parseDouble(view.txtPrecio.getText().trim()));
        c.setCategoria(view.cbCategoria.getValue());
        c.setProveedor(view.rbNacional.isSelected() ? "Nacional" : "Extranjero");
        return c;
    }

    // Pide la lista de activos al DAO y la carga en el TableView
    private void cargarTabla() {
        view.tabla.setItems(FXCollections.observableArrayList(dao.listar()));
    }

    // Deja los controles en blanco y reinicia idSeleccionado a 0
    private void limpiar() {
        idSeleccionado = 0;
        view.txtProducto.clear();
        view.txtPrecio.clear();
        view.cbCategoria.setValue(null);
        view.rbExtranjero.setSelected(true);
        view.tabla.getSelectionModel().clearSelection();
    }
}