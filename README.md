# 📸 FotoExpres - Sistema de Alquiler de Cámaras

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

Sistema de gestión de alquiler de cámaras fotográficas desarrollado en Java con arquitectura MVC (Modelo-Vista-Controlador).

## 🚀 Características

- Gestión de inventario de cámaras fotográficas
- Sistema de alquiler con control de fechas
- Penalizaciones por devolución tardía (3 meses de bloqueo)
- Interfaz de consola intuitiva
- Validación de reglas de negocio
- Código limpio y documentado en español

## 🛠️ Requisitos

- Java JDK 8 o superior
- Maven (para gestión de dependencias)

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   ├── controller/     # Lógica de control
│   │   │   └── RentalManager.java
│   │   ├── model/          # Modelos de datos
│   │   │   ├── Camera.java
│   │   │   ├── DSLRCamera.java
│   │   │   └── Rental.java
│   │   └── MainApp.java    # Punto de entrada
│   └── resources/          # Recursos (si los hay)
└── test/                   # Pruebas unitarias (pendiente)
```

## 🚦 Cómo Ejecutar

1. Clona el repositorio:
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd fotoexpress
   ```

2. Compila el proyecto:
   ```bash
   javac -d bin src/main/java/**/*.java
   ```

3. Ejecuta la aplicación:
   ```bash
   java -cp bin MainApp
   ```

## 🛠️ Tecnologías Utilizadas
- Lenguaje: Java 17
- Patrones de Diseño: MVC, Inyección de Dependencias
- Herramientas: Maven, Git
- Control de Versiones: Git

## 🎮 Uso

El sistema presenta un menú interactivo con las siguientes opciones:

1. **Ver cámaras disponibles**: Muestra el listado de cámaras que están disponibles para alquilar.
2. **Alquilar una cámara**: Permite alquilar una cámara ingresando el ID de la cámara y el ID del cliente.
3. **Devolver una cámara**: Registra la devolución de una cámara y aplica penalizaciones si es necesario.
4. **Ver cámaras alquiladas**: Muestra el listado de cámaras actualmente alquiladas.
5. **Salir**: Cierra la aplicación.

## 📝 Reglas de Negocio

- Un cliente solo puede alquilar una cámara a la vez.
- El período máximo de alquiler es de 8 días.
- Si un cliente devuelve una cámara después de la fecha límite, será penalizado y no podrá alquilar por 3 meses.
- El sistema muestra automáticamente el costo total del alquiler al devolver una cámara.

## 📊 Ejemplo de Uso

1. Seleccione la opción 1 para ver las cámaras disponibles.
2. Seleccione la opción 2 para alquilar una cámara.
3. Ingrese el ID de la cámara y su ID de cliente cuando se le solicite.
4. Para devolver una cámara, seleccione la opción 3 e ingrese el ID de la cámara.
5. Verifique las cámaras alquiladas con la opción 4.

## 📚 Documentación Adicional

- [Guía del Usuario](GUIA.md) - Instrucciones detalladas de uso
- [Especificación Técnica](ESPECIFICACION.md) - Detalles de implementación

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

---

Desarrollado con ❤️ por Cesar Londoño para FotoExpres © 2025 Para la materia de POO de Ingenieria Informatica
