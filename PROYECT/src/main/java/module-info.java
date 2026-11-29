module emanuel.flores.lizarbe.proyect {

    // === 1. LIBRERÍAS QUE USA TU PROYECTO ===
    requires javafx.controls;                  // Controles UI: Button, TextField, ComboBox, RadioButton, TableView, etc.
    requires javafx.fxml;                      // Soporte FXML (por si usas alguna vista .fxml)
    requires java.sql;                         // Conexión y consultas BD: Connection, PreparedStatement, ResultSet
    requires io.github.cdimascio.dotenv.java;  // Lectura de variables desde tu archivo .env
    requires static lombok;                    // Anotaciones @Data, @AllArgsConstructor, etc. al compilar

    // === 2. PERMISOS INTERNOS PARA JAVAFX ===
    opens emanuel.flores.lizarbe.proyect to javafx.fxml, javafx.graphics;
    opens emanuel.flores.lizarbe.proyect.controller to javafx.fxml;
    opens emanuel.flores.lizarbe.proyect.model to javafx.base;       // Clave para que TableView lea los atributos de Caso
    opens emanuel.flores.lizarbe.proyect.view to javafx.fxml, javafx.graphics;

    // === 3. PAQUETES EXPUESTOS PARA EJECUTAR LA APP ===
    exports emanuel.flores.lizarbe.proyect;         // Permite lanzar ProyectAplication
    exports emanuel.flores.lizarbe.proyect.view;    // Permite mostrar CasoView desde la ventana principal
}