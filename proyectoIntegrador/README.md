# EA4 - Proyecto integrador

Calculadora de descuentos con Swing, expresion lambda y conexion JDBC a SQLite. Solo Java estandar (sin frameworks).

## Ejecutar (desde la raiz del repositorio)

```bash
javac -d out/pi $(find proyectoIntegrador -name "*.java")
java -cp "out/pi:proyectoIntegrador/lib/*" aplicacion.Main
```

En Windows cambie `:` por `;` en el classpath. Requiere JDK 17 o superior.

## Estructura

```
proyectoIntegrador/
├── aplicacion/Main.java                 -> arma las dependencias y abre la ventana
├── modelo/                              -> Producto (abstracta), Bebida, Comida y records de resultado
├── descuento/ReglaDescuento.java        -> interfaz funcional
├── descuento/ReglasDescuento.java       -> reglas como expresiones lambda
├── servicio/CalculadoraDescuento.java   -> aplica la regla recibida
├── servicio/Catalogo.java               -> productos de ejemplo
├── persistencia/ConexionBD.java         -> abstraccion de la conexion
├── persistencia/ConexionSqlite.java     -> JDBC con try-with-resources
├── vista/VentanaDescuento.java          -> JFrame, JTextField, JButton, JTextArea
├── lib/sqlite-jdbc-3.46.1.3.jar         -> driver JDBC
├── evidencias/                          -> capturas de ejecucion
└── docs/                                -> informe y diagrama UML
```
