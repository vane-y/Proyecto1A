# Casos de prueba: Problema 2 (evaluador de impuestos)

Orden de captura: precio, p, q.

Reglas: p ∧ q → 0 %, p ⊕ q → 8 %, ¬p ∧ ¬q → 16 %.
Fórmulas: impuesto = precio × tasa / 100 y total = precio + impuesto.

**Criterio de comparación:** los resultados son exactos, por lo que se comparan completos. Java escribe `1.08E8` en lugar de 108000000.0 cuando el valor llega a diez millones, y ambas formas son equivalentes.

| Caso | Entradas (precio, p, q) | Cálculo manual | Esperado (tasa / impuesto / total) | Obtenido | Coincide |
|---|---|---|---|---|---|
| 1 | 1000000, 1, 1 | p ∧ q = V; tasa 0 %; 1000000×0/100 = 0 | 0% / 0.0 / 1000000.0 | 0% / 0.0 / 1000000.0 | Sí |
| 2 | 1000000, 1, 0 | p ⊕ q = V; tasa 8 %; 1000000×8/100 = 80000 | 8% / 80000.0 / 1080000.0 | 8% / 80000.0 / 1080000.0 | Sí |
| 3 | 1000000, 0, 1 | p ⊕ q = V; tasa 8 %; 1000000×8/100 = 80000 | 8% / 80000.0 / 1080000.0 | 8% / 80000.0 / 1080000.0 | Sí |
| 4 | 1000000, 0, 0 | ¬p ∧ ¬q = V; tasa 16 %; 1000000×16/100 = 160000 | 16% / 160000.0 / 1160000.0 | 16% / 160000.0 / 1160000.0 | Sí |
| 5 | 5000000, 0, 0 | tasa 16 %; 5000000×16/100 = 800000 | 16% / 800000.0 / 5800000.0 | 16% / 800000.0 / 5800000.0 | Sí |
| 6 | 8500000, 1, 0 | tasa 8 %; 8500000×8/100 = 680000 | 8% / 680000.0 / 9180000.0 | 8% / 680000.0 / 9180000.0 | Sí |
| 7 | 20000000, 0, 0 | tasa 16 %; 20000000×16/100 = 3200000 | 16% / 3200000.0 / 2.32E7 | 16% / 3200000.0 / 2.32E7 | Sí |
| 8 | 50000000, 1, 1 | tasa 0 %; impuesto 0 | 0% / 0.0 / 5.0E7 | 0% / 0.0 / 5.0E7 | Sí |
| 9 | 100000000, 1, 0 | tasa 8 %; 100000000×8/100 = 8000000 | 8% / 8000000.0 / 1.08E8 | 8% / 8000000.0 / 1.08E8 | Sí |
| 10 | 2000000000, 0, 0 | tasa 16 %; 2000000000×16/100 = 320000000 | 16% / 3.2E8 / 2.32E9 | 16% / 3.2E8 / 2.32E9 | Sí |

## Qué cubre cada caso

- **Las cuatro combinaciones de p y q con el mismo precio:** 1, 2, 3 y 4.
- **Precios medianos y grandes con distintas reglas:** 5, 6, 7 y 8.
- **Valores muy grandes (notación científica):** 7, 8, 9 y 10.

## Pruebas de validación (complementarias)

Además de los diez casos, el programa debe rechazar datos inválidos:

| Entradas (precio, p, q) | Esperado | Obtenido | Coincide |
|---|---|---|---|
| -500, 1, 1 | Error: el precio no puede ser negativo. | Error: el precio no puede ser negativo. | Sí |
| 5000, 2, 1 | Error: escribe solo 1 o 0. | Error: escribe solo 1 o 0. | Sí |
| 5000, 1, 3 | Error: escribe solo 1 o 0. | Error: escribe solo 1 o 0. | Sí |

## Errores detectados y correcciones

Ninguno. Los 10 casos principales y las 3 validaciones coinciden con lo esperado.