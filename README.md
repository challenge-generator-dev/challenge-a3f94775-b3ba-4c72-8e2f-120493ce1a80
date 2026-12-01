# Desarrollo de API REST de inventario con validaciones

El sistema de inventario de una tienda en línea requiere un servicio REST que gestione productos. Cada producto tiene un nombre, precio, stock y categoría. El servicio debe validar que los nombres de productos no se dupliquen y que los precios no sean negativos. Además, debe manejar errores de validación de manera adecuada.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de inventario con validaciones |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de la funcionalidad básica

**Objetivo:** Crear un servicio REST que permita registrar productos con validación de nombre y precio.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Diseña un servicio REST que acepte productos con nombre, precio, stock y categoría.
- Implementa la validación para asegurar que los nombres de productos no se dupliquen y que los precios no sean negativos.
- Define cómo el servicio responderá ante una validación fallida.

**Entregable:** Servicio REST que registra productos con validación de nombre y precio.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar la información de los productos.
- Piensa en cómo manejar los errores de validación de manera clara para el usuario.

</details>

### Fase 2: Adición de pruebas unitarias

**Objetivo:** Agregar pruebas unitarias al servicio REST para asegurar la correcta validación de productos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Escribe pruebas unitarias para validar que el servicio rechaza productos con nombres duplicados y precios negativos.
- Asegura que las pruebas cubran diferentes escenarios de validación.

**Entregable:** Pruebas unitarias que validan el servicio REST.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que las pruebas unitarias deben ser independientes y cubrir diferentes casos de uso.
- Piensa en cómo simular diferentes entradas para probar la validación.

</details>

### Fase 3: Refactorización y optimización

**Objetivo:** Refactorizar el código para mejorar su legibilidad y rendimiento, y optimizar las validaciones.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Refactorizar la pieza `ProductService` (p1) para extraer la lógica de validación a un colaborador exclusivo (`ProductValidator`).
- Optimizar las validaciones en `ProductValidator` para evitar repetición de código y mejorar legibilidad.
- Asegurar que las pruebas unitarias (p3) sigan pasando después de la refactorización.

**Entregable:** Código refactorizado y optimizado del servicio REST.

<details>
<summary>Pistas de conocimiento</summary>

- Considera patrones de diseño que puedan mejorar la estructura del código.
- Piensa en cómo reducir la complejidad de las validaciones.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un servicio REST y cómo se utiliza en este contexto?
- **paraQueSirve**: ¿Para qué sirve validar los productos en el servicio REST?
- **comoSeUsa**: ¿Cómo se usa el servicio REST para registrar productos?
- **erroresComunes**: ¿Cuáles son los errores comunes al validar productos y cómo se manejan?
- **queDecisionesImplica**: ¿Qué decisiones implica la refactorización y optimización del código?

## Criterios de Evaluacion

- Implementación de la funcionalidad básica del servicio REST.
- Adición de pruebas unitarias que validan el servicio REST.
- Refactorización y optimización del código del servicio REST.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de la funcionalidad básica | Implementación de lógica de negocio con validaciones | `src/main/java/application/ProductService.java:ProductService` | El servicio REST debe permitir registrar un producto con nombre y precio válidos.; El servicio REST debe rechazar productos con nombre vacío o precio negativo. | — | — |
| f1 — Implementación de la funcionalidad básica | Exposición de endpoints REST | `src/main/java/application/ProductController.java:ProductController` | El servicio REST debe permitir registrar un producto con nombre y precio válidos.; El servicio REST debe rechazar productos con nombre vacío o precio negativo. | — | — |
| f2 — Adición de pruebas unitarias | Escritura de pruebas unitarias para lógica de negocio | — | Las pruebas unitarias deben cubrir casos de éxito y error para la validación de productos. | — | — |
| f3 — Refactorización y optimización | Refactorización y centralización de validaciones | `src/main/java/application/ProductValidator.java:ProductValidator` | El código debe estar refactorizado sin cambiar su comportamiento externo.; Las validaciones deben estar optimizadas y centralizadas en una sola pieza. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
