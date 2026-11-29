package emanuel.flores.lizarbe.proyect.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Caso {
    private int id;
    private String producto;      // TextField
    private double precio;        // TextField
    private String categoria;   // ComboBox
    private String proveedor;   // RadioButton
    private String estado;      // 'A' = Activo, 'I' = Inactivo (Eliminado lógico)
}