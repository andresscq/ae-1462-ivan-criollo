# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador?

Es la capa que recibe las peticiones HTTP y devuelve respuestas al cliente.

## 2. ¿Qué responsabilidad tiene la capa de servicio?

Contener la lógica de negocio y coordinar el flujo de la aplicación.

## 3. ¿Qué hace el repositorio?

Permite guardar y consultar información en la base de datos.

## 4. ¿Qué es una entidad?

Es una clase que representa una tabla de la base de datos.

## 5. ¿Para qué sirve un DTO?

Para transportar datos entre capas sin exponer directamente la entidad.

## 6. ¿Cuál es la diferencia entre Request y Response?

Request contiene los datos de entrada y Response los datos de salida.

## 7. ¿Por qué separamos la aplicación en capas?

Porque facilita el mantenimiento, organización y reutilización del código.

## 8. ¿Qué anotación se usa para un controlador REST y para un servicio?

@RestController para controladores y @Service para servicios.

## 9. ¿Qué hace @RequestBody?

Convierte el JSON recibido en un objeto Kotlin.

## 10. ¿Cuál es el flujo de un request?

Controller → Service → Repository → Base de Datos → Repository → Service → Controller.
