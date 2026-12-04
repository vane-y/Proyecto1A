# Proyecto1A SimuVector-TIC

Programas de Cálculo Geométrico-Vectorial y Evaluador de Impuestos Tecnológicos mediante Operaciones Lógicas.

Proyecto integrador de primer semestre de Ingeniería en Tecnologías de la Información y Comunicaciones, Instituto Tecnológico Superior del Occidente del Estado de Hidalgo (ITSOEH).

## Resumen

El proyecto reúne dos programas de consola en Java:

1. **Cálculo geométrico-vectorial:** calcula los incrementos Δx y Δy y la magnitud del vector entre dos puntos del plano, P1(x1, y1) y P2(x2, y2).
2. **Financiero-Logico:** determina la tasa de impuesto (0 %, 8 % o 16 %) de un equipo informático según dos proposiciones lógicas, p (comprador estudiante acreditado) y q (equipo de catálogo educativo), y calcula el impuesto y el total a pagar.

Se trabajó con el modelo de las 6 D's. Cada programa se verificó con diez pruebas manuales, calculando primero el resultado a mano y comparándolo después con la ejecución. El avance se organizó con ramas y Pull Requests, y se registró en `TAREAS.md`.

## Integrantes

| Nombre | Matrícula | Usuario de GitHub |
|---|---|---|
|  [Yetzarin Vanessa Peña Perez] | [260110804] | [vane-y] |

Los datos completos (correo institucional, fotografía y página personal) están en la página del proyecto.

## Enlaces

- **Página del proyecto:** [https://vane-y.github.io/Proyecto1A/](URL de pagina)
- **Código y documentación del problema 1 (distancia):** [problemas/problema-1](problemas/problema-1/README.md)
- **Código y documentación del problema 2 (impuestos):** [problemas/problema-2](problemas/problema-2/README.md)
- **Pruebas del problema 1:** [casos-prueba.md](problemas/problema-1/pruebas/casos-prueba.md)
- **Pruebas del problema 2:** [casos-prueba.md](problemas/problema-2/pruebas/casos-prueba.md)
- **Presentación (PDF):** [presentacion.pdf](presentacion/presentacion.pdf)
- **Presentación (editable):** [presentacion.pptx](presentacion/presentacion.pptx)
- **Registro de tareas:** [TAREAS.md](TAREAS.md)
- **Guía de la actividad:** [docs/](docs/)

## Cómo ejecutar los programas

Requiere el JDK de Java. Desde la raíz del repositorio:

```
cd problemas/problema-1/src
javac Problema1.java
java Problema1
```

Para el problema 2, usa `problema-2` y `Problema2`. Las instrucciones detalladas y los ejemplos están en el README de cada problema.

## Estructura del repositorio

```
index.html            Página del proyecto
css/estilos.css       Estilos de la página
img/                  Fotografías y resultados
problemas/            Código, documentación y pruebas de cada problema
presentacion/         Presentación final
docs/                 Guía de la actividad y revisión final
TAREAS.md             Registro de tareas y participación
```