# Tarea 4 - Programación I

Sistema de gestión de usuarios en Java con Swing, MySQL y una arquitectura orientada a objetos
basada en interfaces, clases abstractas y patrones de diseño.

## Requisitos

- Java 8 o superior (desarrollado y compilado con JDK 17+)
- MySQL Server en `localhost:3306`
- Driver JDBC: `lib/mysql-connector-j-26.10.0.jar` (incluido en el repositorio)

## Estructura del proyecto

```
src/
├── Main.java              Punto de entrada
├── Vista.java             Interfaz de contrato de las pantallas
├── VentanaBase.java       Clase abstracta base de todas las ventanas
├── Login.java             Inicio de sesión
├── Registro.java          Alta de cuentas
├── VentanaPrincipal.java  Listado, edición y eliminación de usuarios
├── AgregarUsuario.java    Formulario de alta dentro de la ventana principal
├── EditarUsuario.java     Formulario de edición dentro de la ventana principal
├── Componentes.java       Fábrica de componentes Swing reutilizables
├── Tema.java              Paleta de colores, tipografías y estilo global
├── Usuario.java           Entidad de dominio
├── UsuarioDAO.java        Interfaz de persistencia
├── UsuarioDAOImpl.java    Implementación JDBC de la persistencia
├── FabricaDAO.java        Fábrica de objetos DAO
├── FabricaVentanas.java   Fábrica de ventanas
├── Conexion.java          Singleton de conexión a MySQL
├── Hash.java              Utilidad de hash SHA-256 para contraseñas
├── Validaciones.java      Utilidad de validación de datos de entrada
└── sql/UsuarioSchema.sql  Script de creación de la base de datos
```

## Base de datos

Crear la base de datos y la tabla ejecutando el script:

```bash
mysql -u root -p < src/sql/UsuarioSchema.sql
```

La conexión usa `localhost:3306`, base `tarea4_db`, usuario `root` y contraseña vacía.
Esas credenciales están en [Conexion.java](src/Conexion.java).

Las contraseñas se almacenan con hash SHA-256, no en texto plano. Si la base de datos ya tenía
usuarios creados con la versión anterior (contraseña en texto plano), esos usuarios ya no podrán
iniciar sesión: elimínalos y vuelve a registrarlos.

## Ejecución

Desde Eclipse: importar el proyecto existente desde el directorio raíz y ejecutar `Main.java`.

Desde la terminal:

```bash
javac -encoding UTF-8 -cp "lib/mysql-connector-j-26.10.0.jar" -d out src/*.java
java -cp "out;lib/mysql-connector-j-26.10.0.jar" Main
```

En Linux/macOS el separador de clases es `:` en lugar de `;`.

## Programación orientada a objetos

### Abstracción

- `Vista` (interfaz) define el contrato `abrir()` que cumple toda pantalla.
- `VentanaBase` (clase abstracta) centraliza título, tamaño, tema, icono, botón de cierre, el DAO
  compartido y el panel vertical; delega el contenido concreto en `construir()`, que es abstracto.
- `UsuarioDAO` (interfaz) define el contrato de persistencia sin exponer JDBC.
- `Validaciones`, `Hash`, `Tema` y `Componentes` abstraen operaciones reutilizables.

### Encapsulamiento

- `Usuario` expone únicamente getters; sus campos son `private final` e inmutables.
- `Conexion` oculta la instancia estática y su `Connection`; el constructor es privado.
- `FabricaDAO` y `FabricaVentanas` tienen constructores privados.
- `Conexion` no expone las credenciales fuera de la clase.

### Herencia

- `Login`, `Registro`, `VentanaPrincipal`, `AgregarUsuario` y `EditarUsuario` extienden de
  `VentanaBase`, que hereda de `JFrame` e implementa `Vista`.
- `Componentes.RenderizadorCeldas` y `Componentes.RenderizadorCabecera` extienden de
  `DefaultTableCellRenderer`.
- `VentanaPrincipal` usa un `DefaultTableModel` anónimo que sobrescribe `isCellEditable`.

### Polimorfismo

- `FabricaVentanas.crear(...)` devuelve un `Vista` y el invocador llama a `abrir()` sin conocer la
  clase concreta: la misma invocación funciona para `Login`, `Registro` y `VentanaPrincipal`.
- Las ventanas se relacionan contra la interfaz `UsuarioDAO`, por lo que pueden recibir cualquier
  implementación sin modificar el código de la vista.
- `RenderizadorCeldas` y `RenderizadorCabecera` sobrescriben
  `getTableCellRendererComponent` y son intercambiables por Swing.
- El `DefaultTableModel` anónimo de la tabla sobrescribe `isCellEditable`.

## Patrones de diseño

### Singleton

`Conexion` mantiene una única instancia de conexión a MySQL: constructor privado, método estático
`getInstancia()` y revalidación de la conexión si fue cerrada. El cierre se realiza con
`Conexion.cerrar()` desde un shutdown hook en `Main`.

### Factory

- `FabricaVentanas` centraliza la creación de las pantallas: `crear(Tipo)` para las ventanas sin
  dependencias y `crearAgregar(...)` / `crearEditar(...)` para las que reciben su ventana padre.
- `FabricaDAO.crearUsuarioDAO()` entrega la implementación de persistencia, de modo que las vistas
  nunca dependan de una clase concreta del DAO.

### Template Method

`VentanaBase.abrir()` define la secuencia común (construir y mostrar) y delega la parte variable en
el método abstracto `construir()` que implementa cada ventana.
