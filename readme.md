# Explicación del Código de la Aplicación SQLiteApp

Esta aplicación de Android es un ejemplo sencillo que demuestra las operaciones básicas de una base de datos SQLite. Las operaciones CRUD (Crear, Leer, Actualizar, Borrar) se ejecutan en la `MainActivity` cuando se inicia la aplicación, y los resultados se registran en Logcat.

## Archivos Clave

### 1. `UserContract.kt`

Este archivo define el esquema de la base de datos. El uso de una clase de contrato es una buena práctica porque permite definir constantes para los nombres de las tablas y las columnas de forma centralizada. Esto evita errores tipográficos y facilita la modificación de la estructura de la base de datos.

- **`UserContract.UserEntry`**: Define el nombre de la tabla (`users`) y los nombres de las columnas (`name`, `email`).

### 2. `UserDbHelper.kt`

Esta clase auxiliar gestiona la creación y actualización de la base de datos. Extiende `SQLiteOpenHelper`.

- **`onCreate()`**: Se llama cuando la base de datos se crea por primera vez. Ejecuta la sentencia SQL para crear la tabla `users`.
- **`onUpgrade()`**: Se llama cuando se actualiza la versión de la base de datos. En este ejemplo, simplemente borra la tabla existente y la vuelve a crear. En una aplicación real, se necesitaría una estrategia de migración más sofisticada para no perder los datos de los usuarios.

### 3. `MainActivity.kt`

Esta es la actividad principal de la aplicación. En el método `onCreate`, se realizan las siguientes operaciones en la base de datos:

1.  **Insertar**: Se crea un nuevo usuario con el nombre "Juan" y el correo electrónico "juan@example.com" y se inserta en la base de datos.
2.  **Seleccionar (Leer)**: Se realiza una consulta para obtener todos los usuarios de la base de datos y se imprime la información de cada usuario en Logcat.
3.  **Actualizar**: Se actualiza el nombre del usuario con el correo electrónico "juan@example.com" a "Juan Actualizado".
4.  **Borrar**: Se elimina de la base de datos al usuario cuyo nombre es "Juan Actualizado".
