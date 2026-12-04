# Problema 1: Cálculo geométrico-vectorial

## Enunciado y propósito

En el procesamiento de gráficos por computadora y en el modelado de redes, los desplazamientos y las distancias se representan con coordenadas en un plano cartesiano 2D. Este programa de consola calcula cuánto varía la posición entre dos puntos, P1(x1, y1) y P2(x2, y2), y la magnitud del vector que los une.

## Fórmulas

- Incremento en el eje X: **Δx = x2 − x1**
- Incremento en el eje Y: **Δy = y2 − y1**
- Magnitud del vector (distancia): **d = √(Δx² + Δy²)**

Los incrementos son los catetos de un triángulo rectángulo y la distancia es su hipotenusa, por lo que se aplica el Teorema de Pitágoras.

## Entradas y salidas

**Entradas** (en este orden):

| Dato | Tipo en Java | Valores válidos |
|---|---|---|
| x1 | `double` | Cualquier número real |
| y1 | `double` | Cualquier número real |
| x2 | `double` | Cualquier número real |
| y2 | `double` | Cualquier número real |

**Salidas:**

- Cambio en x (Δx).
- Cambio en y (Δy).
- Distancia entre P1 y P2 (d).

## Procedimiento de solución

1. Leer x1, y1, x2 y y2.
2. Calcular `dx = x2 - x1`.
3. Calcular `dy = y2 - y1`.
4. Calcular `d = raíz(dx² + dy²)`.
5. Mostrar dx, dy y d.

### Pseudocódigo

```
INICIO
  LEER x1, y1, x2, y2
  dx = x2 - x1
  dy = y2 - y1
  d = RAIZ(dx^2 + dy^2)
  MOSTRAR dx, dy, d
FIN
```

## Explicación del programa

- **`Scanner`:** lee los datos que el usuario escribe en la terminal.
- **`double`:** guarda las coordenadas y admite decimales y negativos.
- **`dx` y `dy`:** guardan los incrementos en cada eje.
- **`Math.pow(dx, 2)`:** eleva el incremento al cuadrado.
- **`Math.sqrt(...)`:** obtiene la raíz cuadrada de la suma de los cuadrados.
- **`System.out.println`:** muestra los resultados.

El código está en [src/Problema1.java](src/Problema1.java).

## Cómo compilar y ejecutar

Requiere tener instalado el JDK de Java. Desde la raíz del repositorio:

```
cd problemas/problema-1/src
javac Problema1.java
java Problema1
```

El programa pide los datos en este orden: x1, y1, x2 y y2. Escribe cada número y pulsa Enter. Usa punto como separador decimal (por ejemplo `1.5`).

### Ejemplo explicado

Se quiere conocer la distancia entre P1(0, 0) y P2(3, 4).

```
Punto inicial P1
  x1: 0
  y1: 0
Punto final P2
  x2: 3
  y2: 4
Cambio en x: 3.0
Cambio en y: 4.0
Distancia entre P1 y P2: 5.0
```

Δx = 3 − 0 = 3 y Δy = 4 − 0 = 4. Entonces d = √(3² + 4²) = √25 = 5.

## Limitaciones

- Si se escribe una letra o se usa coma como separador decimal, Java lanza `InputMismatchException` y el programa se detiene.
- El programa calcula una sola vez por ejecución (no se usan ciclos en este semestre).
- `double` guarda unas 15 a 16 cifras significativas, y con incrementos extremadamente grandes la distancia puede salir `Infinity`.
- Java muestra números de diez millones o más en notación científica (por ejemplo `1.0E7`).
- Raíces no exactas, como √2, se muestran con muchos decimales (`1.4142135623730951`).

## Pruebas

Los diez casos de prueba, con su cálculo manual y la comparación de resultados, están en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).