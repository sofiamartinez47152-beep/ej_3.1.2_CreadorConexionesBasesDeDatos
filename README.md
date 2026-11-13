# Ejercicio 3.1.2 - Creador de Conexiones a Motores de Base de Datos
## Contexto del Problema
- Un software de administración de bases de datos debe conectarse opcionalmente a diferentes motores (como SQLite o PostgreSQL) dependiendo de los parámetros configurados por el usuario, requiriendo un punto de creación unificado.
## Objetivo
- Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.
### Requisitos funcionales:
* Proveer una interfaz de conexión genérica que declare métodos para ejecutar consultas de prueba.
* Implementar creadores específicos para cada motor de base de datos que devuelvan su respectivo conector configurado.
### Restricciones técnicas:
* La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que utiliza la conexión.
* Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar la conexión adecuada.
# Salida por Consola
<img width="753" height="299" alt="image" src="https://github.com/user-attachments/assets/bab70e03-6ab7-41cb-af62-33ad395fe844" />
