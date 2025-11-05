Práctica 4: Programación Dinámica

Ismael Cabrera Arroyo

En esta práctica implementamos tres versiones de un programa que calcula la distancia de edición entre dos textos. Este problema permite medir la similitud entre documentos, tomando en cuenta los costos de insertar, eliminar o reemplazar caracteres. La finalidad es comparar el desempeño entre las tres aproximaciones y analizar su eficiencia en distintos tamaños de entrada.

El sistema recibe como entrada dos archivos de texto plano en formato UTF-8 y devuelve la longitud de ambos textos, la distancia de edición obtenida por cada método y el tiempo de ejecución correspondiente. Si alguna versión tarda más de 10 segundos en calcular el resultado, se muestra el mensaje “tiempo límite para resolver el problema excedido”.

Versiones Hechas

1. Recursiva sin memoización:
   Implementa el algoritmo de distancia de edición mediante llamadas recursivas. Es el método más ineficiente, lo que lo hace inutil para textos medianos o grandes. Solo es útil para analizar el crecimiento de tiempo y observar el impacto de la falta de optimización.

2. Recursiva con memoización:
   Implementa la misma lógica recursiva, pero almacenando los resultados intermedios en una tabla bidimensional para evitar cálculos repetidos. Es significativamente más rápida que la versión recursiva simple, aunque su consumo de memoria puede ser grande tambien.

3. Iterativa con programación dinámica:
   Utiliza una matriz iterativa para calcular la distancia de manera ascendente. Es el método más eficiente y estable, con mejor manejo de memoria y menor sobrecarga de llamadas. Es ideal para textos de gran tamaño.

Clases

1. DistanciaEdicionRecursiva
   Contiene la implementación del algoritmo recursivo sin memoización. Incluye manejo básico de errores y advertencia para textos grandes.
2. DistanciaEdicionMemoizada
   Implementa la versión recursiva con almacenamiento en una tabla. Permite calcular distancias de textos medianos en tiempos cortos.
3. DistanciaEdicionIterativa
   Contiene la versión iterativa del algoritmo utilizando programación dinámica. Es la más eficiente y recomendada para textos largos.
4. MainEdicion
   Programa principal que solicita al usuario los nombres de los archivos, lee los textos y ejecuta las tres versiones del algoritmo.
   Incluye medición de tiempos en milisegundos con System.nanoTime() y un control de tiempo máximo de 10 segundos mediante ExecutorService.

Archivos de texto (tienen que estar en la misma carpeta que el src, al mismo nivel)
   Archivos de prueba con diferentes longitudes y niveles de similitud para generar resultados comparativos y sus gráficas.

Comparación de desempeño

Los resultados experimentales muestran una diferencia grande en la eficiencia de los métodos.

La versión recursiva simple se vuelve completamente inutil desde los con textos de 50 caracteres. 
La versión con memoización logra resultados en rapidos para tamaños de hasta 5000 caracteres, aunque se satura en textos de 50000 caracteres. 
La versión iterativa, en cambio, mantiene tiempos mucho mas rapidos incluso en textos grandes, pero de igual forma en textos de 50000 caracteres falla.

Tiempo dedicado
Ismael Cabrera Arroyo: 5 hrs
4 hrs: Implementación de las tres versiones (recursiva, memoizada e iterativa) del algoritmo de distancia de edición.
1 hr: Análisis y documentación de resultados, comparación de desempeño y elaboración del archivo README.
