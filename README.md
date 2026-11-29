# Sistema de Gestión - JavaFX + MySQL (MVC)

Aplicación de escritorio en **Java 17** y **JavaFX 21** conectada a **MySQL 8.0.4** (Local o AWS RDS) bajo arquitectura **MVC**.

---

## 🛠️ Tecnologías y Versiones

* **Java (JDK):** `17`
* **JavaFX:** `21.0.6` (`javafx-controls`, `javafx-fxml`)
* **MySQL Server:** `8.0.4` | **Driver JDBC (`mysql-connector-j`):** `8.4.0`
* **Maven:** `3.9+` (incluye Maven Wrapper `mvnw`)
* **Dotenv Java:** `3.0.0` (manejo de `.env`)
* **Lombok:** `1.18.36`

---

## ⚙️ Antes de Ejecutar

1. **Crear archivo `.env`:** Copia `.env.example`, renómbralo a `.env` en la raíz del proyecto y pon tus credenciales:
   ```env
   DB_HOST=localhost
   DB_PORT=3306
   DB_NAME=bd_hackathon
   DB_USER=root
   DB_PASS=tu_password

##Windows (CMD / PowerShell):
mvnw.cmd clean javafx:run

###Linux / macOS / Git Bash(SUGERIDO):
./mvnw clean javafx:run

###Con Maven instalado globalmente:
mvn clean javafx:run