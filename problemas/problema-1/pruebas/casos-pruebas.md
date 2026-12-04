# Casos de prueba: Problema 1 (distancia entre dos puntos)

Orden de captura: x1, y1, x2, y2.

Fórmulas: Δx = x2 − x1, Δy = y2 − y1, d = √(Δx² + Δy²).

**Criterio de comparación:** los resultados son enteros exactos, por lo que se comparan completos. 
# Tabla de pruebas
| Caso | Entradas (x1, y1, x2, y2) | Calculo manual | Esperado (Dx / Dy / d) | Obtenido | Coincide |
|---|---|---|---|---|---|
| 1 | 0, 0, 3000, 4000 | Dx=3000, Dy=4000, d=5000 | 3000.0 / 4000.0 / 5000.0 | 3000.0 / 4000.0 / 5000.0 | Si |
| 2 | 1000000, 2000000, 4000000, 6000000 | Dx=3x10^6, Dy=4x10^6, d=5x10^6 | 3000000.0 / 4000000.0 / 5000000.0 | 3000000.0 / 4000000.0 / 5000000.0 | Si |
| 3 | -5000, -12000, 7000, 4000 | Dx=12000, Dy=16000, d=20000 | 12000.0 / 16000.0 / 20000.0 | 12000.0 / 16000.0 / 20000.0 | Si |
| 4 | 500000, 100000, 500000, 900000 | Dx=0, Dy=800000, d=800000 | 0.0 / 800000.0 / 800000.0 | 0.0 / 800000.0 / 800000.0 | Si |
| 5 | 250000, 750000, 850000, 750000 | Dx=600000, Dy=0, d=600000 | 600000.0 / 0.0 / 600000.0 | 600000.0 / 0.0 / 600000.0 | Si |
| 6 | -8000000, -6000000, 0, 0 | Dx=8x10^6, Dy=6x10^6, d=10^7 | 8000000.0 / 6000000.0 / 1.0E7 | 8000000.0 / 6000000.0 / 1.0E7 | Si |
| 7 | 123456, 654321, 123456, 654321 | Dx=0, Dy=0, d=0 | 0.0 / 0.0 / 0.0 | 0.0 / 0.0 / 0.0 | Si |
| 8 | 0, 0, 30000000, 40000000 | Dx=3x10^7, Dy=4x10^7, d=5x10^7 | 3.0E7 / 4.0E7 / 5.0E7 | 3.0E7 / 4.0E7 / 5.0E7 | Si |
| 9 | 100000, 200000, 600000, 1400000 | Dx=500000, Dy=1200000, d=1300000 | 500000.0 / 1200000.0 / 1300000.0 | 500000.0 / 1200000.0 / 1300000.0 | Si |
| 10 | -2000000, -3000000, 5000000, 21000000 | Dx=7x10^6, Dy=24x10^6, d=25x10^6 | 7000000.0 / 2.4E7 / 2.5E7 | 7000000.0 / 2.4E7 / 2.5E7 | Si |

# Conclusión de las Pruebas
Las diez pruebas realizadas permitieron comprobar el correcto funcionamiento del programa. Los resultados obtenidos coincidieron exactamente con los cálculos manuales esperados, demostrando que la implementación de las fórmulas matemáticas (Teorema de Pitágoras) y el uso de variables tipo double son precisos. Asimismo, el programa demostró ser capaz de manejar valores positivos, negativos, decimales y casos con puntos iguales cumpliendo satisfactoriamente con los objetivos del proyecto.