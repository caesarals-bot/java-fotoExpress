# Guía del Proyecto: Sistema de Alquiler de Cámaras FotoExpressStudentRental

## Descripción General
Este proyecto implementa un sistema orientado a objetos en Java para gestionar el alquiler de cámaras fotográficas a estudiantes universitarios, aplicando buenas prácticas de programación, arquitectura MVC y diseño limpio. El sistema permite gestionar inventario de cámaras y películas, así como el proceso de alquiler, devolución y penalizaciones por retrasos.

---

## Estructura del Proyecto

### Modelo (Model)
- **Product:** Clase base para productos como cámaras y películas, con atributos comunes.
- **Camera:** Extiende Product, incluye modelo, soporte flash, películas compatibles y tienda de servicio técnico.
- **Film:** Extiende Product, define sensibilidad ISO y formato.
- **TechnicalServiceStore:** Representa una tienda técnica asignada a una marca.
- **Rental:** Controla fechas, estado y cámara alquilada.
- **Client:** Representa al estudiante, controla estado de penalización y alquiler activo.

### Vista (View)
- **ConsoleView:** Implementa interacción por consola para mostrar menú, recibir datos y comunicar mensajes al usuario.

### Controlador (Controller)
- **RentalController:** Orquesta la lógica de negocio, gestiona clientes, cámaras, alquileres, penalizaciones y la interfaz con la vista.

---

## Funcionalidades Clave

- Alquiler de cámaras por máximo 8 días.
- Restricción de un alquiler activo por cliente.
- Penalización de 3 meses por retrasos en la devolución.
- Visualización e interacción mediante consola.
- Inicialización básica con cámara y película de ejemplo.
- Arquitectura MVC para clara separación de responsabilidades.

---

## Detalles Técnicos

- Lenguaje: Java
- Arquitectura: Modelo-Vista-Controlador (MVC)
- Manejo de fechas con `java.time.LocalDate`.
- Uso de listas para colección de películas compatibles.
- Control de estado de alquiler con lógica encapsulada en clases.
- Código limpio, con nombres en inglés y comentarios en español.

---

## Cómo Ejecutar

1. Compilar las clases Java.
2. Ejecutar la clase `Main`.
3. Seguir las instrucciones del menú por consola para alquilar y devolver cámaras.
