# MinecrEFT · Contratos de la Aldea — Proyecto base

Examen Final Transversal · DSY1102 Desarrollo Orientado a Objetos · parejas · 230 minutos.

> La **guía oficial** es `MinecrEFT_Guia_Contratos_Aldea.html` (publicada en AVA junto a este ZIP). Ábranla con doble clic: los lleva misión por misión.

## Qué ya viene hecho (✔ no lo cambies salvo que la guía lo pida)
- `App.java`: clase de inicio que carga la vista.
- `module-info.java`: módulos JavaFX y JDBC, `opens` y `exports`. **Misión 1:** agregar el `requires` del driver.
- `config/ConexionBD.java` y `config/PruebaConexion.java`: conexión documentada para XAMPP y Laragon.
- `dao/ContratoDAO.java` (interfaz) y `dao/PersistenciaException.java`.
- `aldea-view.fxml` (ventana diseñada) y `aldea.css`.
- `scripts/aldea_eft.sql`: base `aldea_eft` y tabla `contratos`.

## Qué construyen ustedes (»)
| Misión | Archivo(s) |
|---|---|
| 0 | `pom.xml` (`<developers>`), `AUTORES.md`, primer commit |
| 1 | `pom.xml` (conector JDBC) y `module-info.java` (`requires`) |
| 2 | `model/Contrato.java` (2 validaciones + `marcarCompletado`), `ContratoRecoleccion`, `ContratoConstruccion` |
| 3 | `dao/ContratoMySQLDAO.java` |
| 4 | `repository/ContratoRepository.java` (`registrar`, `completar`, 1 total) |
| 5 | `aldea-view.fxml` (1 botón) y `controller/AldeaController.java` (`registrar`, `crearContrato`, `completar`) |
| 6 | Pruebas |
| 7 | Subir a GitHub y entregar en AVA |

## Ejecutar
- IntelliJ: botón ▶ **"Aldea Contratos (javafx:run)"**, o panel Maven → Plugins → javafx → `javafx:run`.
- Terminal: `mvn clean javafx:run`

Mientras una misión está pendiente verás mensajes "⛏ MISIÓN X pendiente" en la ventana: es normal.
