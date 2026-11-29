package emanuel.flores.lizarbe.proyect.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Anotaciones de Lombok: generan automáticamente getters, setters, toString y constructores
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Caso {

    // Atributos: deben coincidir con las columnas de tu tabla en MySQL
    // y con el texto que pones en PropertyValueFactory<>("...") dentro de la View
    private int id;             // Llave primaria (AUTO_INCREMENT en MySQL)
    private String producto;    // Viene de un TextField
    private double precio;      // Viene de un TextField (DECIMAL en MySQL)
    private String categoria;   // Viene de un ComboBox
    private String proveedor;   // Viene de un RadioButton
    private String estado;      // 'A' = Activo (se muestra en tabla), 'I' = Inactivo (eliminado lógico)
}