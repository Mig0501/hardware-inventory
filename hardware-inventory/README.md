# Hardware Inventory - ESPE-Tech
## Comparativa de Paradigmas de Programación



## 1. Descripción del Proyecto

Sistema de gestión de inventario de equipos tecnológicos para los laboratorios ESPE-Tech, desarrollado con Spring Boot 3.5. El sistema procesa 10,000 registros de hardware y genera reportes analíticos de disponibilidad y valoración por categoría.

---

## 2. Problema Algorítmico

Dado un conjunto de 10,000 registros de hardware, el sistema debe:

1. Filtrar equipos comprados en los últimos 5 años y en estado ACTIVO
2. Agrupar los equipos por categoría (Laptop, PC, Servidor)
3. Calcular el valor total y promedio de precio por cada categoría
4. Retornar el equipo más caro de cada categoría

---

## 3. Arquitectura del Proyecto

El proyecto sigue una arquitectura en capas desacoplada:

- **Capa de Persistencia:** HardwareEntity define la estructura de datos con atributos id, modelo, categoria, precio, fechaCompra y estado. HardwareRepository gestiona el acceso a la base de datos H2 en memoria.
- **Capa de Negocio:** HardwareService implementa el algoritmo en dos paradigmas distintos dentro del mismo servicio.
- **Capa Web:** HardwareController expone los resultados mediante endpoints REST.
- **Capa AI:** AiService genera automáticamente un resumen dinámico del inventario procesado.

---

## 4. Análisis Comparativo de Paradigmas

### 4.1 Paradigma Imperativo

El paradigma imperativo resuelve el problema mediante estructuras de control tradicionales. Se utilizan bucles for para recorrer los 10,000 registros, instrucciones if para verificar las condiciones de filtrado, estructuras HashMap para agrupar manualmente los equipos por categoría, y acumuladores BigDecimal para calcular totales y promedios. El programador debe indicar explícitamente cada paso del proceso: primero filtrar, luego agrupar, luego calcular, y finalmente construir los objetos de resultado.

**Líneas de código:** aproximadamente 50 líneas para resolver el problema completo.

**Legibilidad:** media. Aunque la lógica es familiar para cualquier programador, el código es verboso y requiere seguir el flujo de ejecución paso a paso para entender qué está haciendo. La intención del código no es inmediatamente evidente a primera vista.

**Facilidad de mantenimiento:** baja. Un cambio en los criterios de filtrado, por ejemplo agregar un nuevo estado o una nueva categoría, implica revisar y modificar múltiples bloques del código distribuidos a lo largo del método. Esto aumenta el riesgo de introducir errores al realizar modificaciones.

---

### 4.2 Paradigma Funcional

El paradigma funcional resuelve el mismo problema mediante la API de Streams de Java. Se utiliza una cadena fluida de operaciones donde filter selecciona los equipos que cumplen las condiciones, groupingBy agrupa automáticamente por categoría, map transforma cada grupo en un objeto de resultado, y Optional maneja de forma segura la búsqueda del equipo más caro. El programador describe qué quiere obtener en lugar de cómo obtenerlo.

**Líneas de código:** aproximadamente 25 líneas, la mitad que el enfoque imperativo para resolver exactamente el mismo problema.

**Legibilidad:** alta. La cadena de Streams se lee casi como lenguaje natural: "tomar todos los equipos, filtrar los activos, filtrar los de los últimos 5 años, agrupar por categoría, calcular totales". La intención del código es inmediatamente clara.

**Facilidad de mantenimiento:** alta. Agregar o modificar un criterio de filtrado se reduce a añadir o cambiar un filter() en la cadena sin afectar el resto del código. Esto minimiza el riesgo de errores al realizar modificaciones y facilita la evolución del sistema.

---

## 5. Tabla Comparativa

| Criterio | Imperativo | Funcional |
|----------|------------|-----------|
| Líneas de código | ~50 líneas | ~25 líneas |
| Legibilidad | Media | Alta |
| Mantenimiento | Difícil | Fácil |
| Depuración | Fácil paso a paso | Más compleja |
| Rendimiento | Similar | Permite parallelStream() |
| Curva de aprendizaje | Baja | Media |

---

## 6. Conclusiones

Ambos paradigmas producen exactamente el mismo resultado al procesar los 10,000 registros de hardware. Sin embargo, el paradigma funcional demuestra ser superior en términos de legibilidad y mantenimiento, logrando expresar la misma lógica con la mitad de líneas de código de forma más clara y concisa.

El paradigma imperativo mantiene su valor en situaciones donde se necesita depurar el código paso a paso, inspeccionar variables intermedias, o cuando el equipo de desarrollo no está familiarizado con la API de Streams. Para proyectos en producción como ESPE-Tech, donde los requerimientos de filtrado y agrupación pueden cambiar frecuentemente, el paradigma funcional ofrece mayor flexibilidad y menor riesgo de introducir errores al modificar la lógica de negocio.

---

## 7. Endpoints

| Endpoint | Paradigma |
|----------|-----------|
| GET http://localhost:8080/api/hardware/imperativo | Imperativo |
| GET http://localhost:8080/api/hardware/funcional | Funcional |

---

## 8. Tecnologías Utilizadas

- Java 21
- Spring Boot 3.5
- Spring Data JPA
- H2 Database (en memoria)
- Lombok
- Maven

---

## 9. Cómo Ejecutar

1. Extraer el proyecto
2. Abrir en IntelliJ IDEA
3. Ejecutar HardwareInventoryApplication.java
4. Acceder a http://localhost:8080/api/hardware/imperativo o http://localhost:8080/api/hardware/funcional