package emanuel.flores.lizarbe.proyect.controller;

import emanuel.flores.lizarbe.proyect.model.Caso;
import emanuel.flores.lizarbe.proyect.model.CasoDAO;
import emanuel.flores.lizarbe.proyect.view.CasoView;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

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
                view.txtPrecio.setText(String.valueOf(seleccionado.getPrecio())); // <-- Cargar precio
                view.cbCategoria.setValue(seleccionado.getCategoria());

                if ("Nacional".equals(seleccionado.getProveedor())) { // <-- Corregido "Nacional"
                    view.rbNacional.setSelected(true);
                } else {
                    view.rbExtranjero.setSelected(true);
                }
            }
        });

        // Botón Registrar
        view.btnRegistrar.setOnAction(e -> {
            if (!validarCampos()) return;

            Caso c = obtenerDatosFormulario();
            dao.insertar(c);
            cargarTabla();
            limpiar();
        });

        // Botón Modificar
        view.btnModificar.setOnAction(e -> {
            if (!validarCampos()) return;

            Caso c = obtenerDatosFormulario();
            c.setId(idSeleccionado);
            dao.actualizar(c);
            cargarTabla();
            limpiar();
        });

        // Botón Eliminar (lógico)
        view.btnEliminar.setOnAction(e -> {
            dao.eliminarLogico(idSeleccionado);
            cargarTabla();
            limpiar();
        });

        // Botón Limpiar
        view.btnLimpiar.setOnAction(e -> limpiar());
    }

    private boolean validarCampos() {
        if (view.txtProducto.getText() == null || view.txtProducto.getText().trim().isEmpty()) {
            mostrarAlerta("El campo Producto está vacío.");
            return false;
        }

        // Validar que el precio no esté vacío y sea un número válido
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

        if (view.cbCategoria.getValue() == null) {
            mostrarAlerta("Debe seleccionar una Categoría.");
            return false;
        }

        if (view.grupoProveedor.getSelectedToggle() == null) {
            mostrarAlerta("Debe seleccionar un Proveedor.");
            return false;
        }

        return true;
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Campos incompletos");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private Caso obtenerDatosFormulario() {
        Caso c = new Caso();
        c.setProducto(view.txtProducto.getText().trim());
        c.setPrecio(Double.parseDouble(view.txtPrecio.getText().trim())); // <-- Guardar precio
        c.setCategoria(view.cbCategoria.getValue());
        c.setProveedor(view.rbNacional.isSelected() ? "Nacional" : "Extranjero");
        return c;
    }

    private void cargarTabla() {
        view.tabla.setItems(FXCollections.observableArrayList(dao.listar()));
    }

    private void limpiar() {
        idSeleccionado = 0;
        view.txtProducto.clear();
        view.txtPrecio.clear(); // <-- Limpiar precio
        view.cbCategoria.setValue(null);
        view.rbExtranjero.setSelected(true);
        view.tabla.getSelectionModel().clearSelection();
    }
}