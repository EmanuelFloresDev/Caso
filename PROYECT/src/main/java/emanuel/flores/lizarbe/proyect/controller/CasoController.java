package emanuel.flores.lizarbe.proyect.controller;

import emanuel.flores.lizarbe.proyect.model.Caso;
import emanuel.flores.lizarbe.proyect.model.CasoDAO;
import emanuel.flores.lizarbe.proyect.view.CasoView;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert; // <-- 1. Importar Alert

public class CasoController {

    private final CasoView view;
    private final CasoDAO dao = new CasoDAO();
    private int idSeleccionado = 0;

    public CasoController(CasoView view) {
        this.view = view;
        cargarTabla();
        configurarEventos();
    }

    private void configurarEventos() {
        view.tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                view.txtProducto.setText(seleccionado.getProducto());
                view.cbCategoria.setValue(seleccionado.getCategoria());
                if ("Nacioanl".equals(seleccionado.getProveedor())) {
                    view.rbAlta.setSelected(true);
                } else {
                    view.rbNormal.setSelected(true);
                }
            }
        });

        // Botón Registrar con validación
        view.btnRegistrar.setOnAction(e -> {
            if (!validarCampos()) return; // <-- 2. Si falta algún campo, frena aquí y muestra la alerta

            Caso c = obtenerDatosFormulario();
            dao.insertar(c);
            cargarTabla();
            limpiar();
        });

        // Botón Modificar (también validado)
        view.btnModificar.setOnAction(e -> {
            if (!validarCampos()) return;

            Caso c = obtenerDatosFormulario();
            c.setId(idSeleccionado);
            dao.actualizar(c);
            cargarTabla();
            limpiar();
        });

        view.btnEliminar.setOnAction(e -> {
            dao.eliminarLogico(idSeleccionado);
            cargarTabla();
            limpiar();
        });

        view.btnLimpiar.setOnAction(e -> limpiar());
    }

    // 3. Método estándar para validar cada tipo de control
    private boolean validarCampos() {
        // Validar TextField (trim() evita que pasen puros espacios en blanco)
        if (view.txtProducto.getText() == null || view.txtProducto.getText().trim().isEmpty()) {
            mostrarAlerta("El campo Nombre está vacío.");
            return false;
        }

        // Validar ComboBox
        if (view.cbCategoria.getValue() == null) {
            mostrarAlerta("Debe seleccionar una Categoría.");
            return false;
        }

        // Validar RadioButton (ToggleGroup)
        if (view.grupoProveedor.getSelectedToggle() == null) {
            mostrarAlerta("Debe seleccionar una Prioridad.");
            return false;
        }

        return true; // Todo completo
    }

    // 4. Ventanita emergente estándar de JavaFX
    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Campos incompletos");
        alert.setHeaderText(null); // Quita el encabezado extra para que se vea más limpia
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private Caso obtenerDatosFormulario() {
        Caso c = new Caso();
        c.setProducto(view.txtProducto.getText().trim());
        c.setCategoria(view.cbCategoria.getValue());
        c.setProveedor(view.rbAlta.isSelected() ? "Nacional" : "Extranjero");
        return c;
    }

    private void cargarTabla() {
        view.tabla.setItems(FXCollections.observableArrayList(dao.listar()));
    }

    private void limpiar() {
        idSeleccionado = 0;
        view.txtProducto.clear();
        view.cbCategoria.setValue(null);
        view.rbNormal.setSelected(true);
        view.tabla.getSelectionModel().clearSelection();
    }
}