Práctica 5: Algoritmos Codiciosos

Ismael Cabrera Arroyo

Descripción

En esta práctica implementamos un sistema completo para comprimir y descomprimir textos alfanuméricos utilizando el algoritmo de Huffman.
El programa lee un archivo con cuatro líneas que contienen:

1. Alfabeto (letras separadas por espacios)
2. Frecuencias correspondientes
3. Texto a codificar
4. Texto a decodificar (codigos binarios separados por espacios)

Texto de prueba: textoHuffman, debe estar a la altura del src en carpetas

El sistema genera:

El código de Huffman para cada símbolo

El texto codificado

El texto decodificado

Estadísticas de compresión (bits totales y UTF-8)

Tiempos de construcción y codificación

Metodos Implementadas

1. Construcción del Árbol de Huffman

Se implementa el algoritmo codicioso clásico utilizando una cola de prioridad (min-heap).
En cada paso se combinan los dos nodos con menor frecuencia hasta construir un árbol completo.


2. Generación de Códigos

Usando un recorrido DFS se asignan códigos binarios:

0 → hijo izquierdo  
1 → hijo derecho

El resultado es una tabla de códigos binarios para cada letra del alfabeto dado.

3. Codificación del Texto

Cada símbolo del texto original se sustituye por su código de Huffman.
Salida: una cadena de codigos binarios.

4. Decodificación de Texto Binario Separado por Espacios

Con la 4ta linea del archivo, decodifica el texto y lo regresa sin espacios.


Comparación de Desempeño

Aunque el tamaño del alfabeto es pequeño, el rendimiento depende del tamaño del texto.
La construcción del árbol es muy rápida, mientras que la codificación crece linealmente con la longitud del mensaje.

Conclusiones

Esta práctica demuestra de manera clara la potencia del algoritmo de Huffman como técnica de compresión sin pérdida mediante estrategias codiciosas. 
La practica también refuerza la importancia de diseñar correctamente los formatos de entrada para facilitar codificacion y decodificación


Tiempo dedicado

Ismael Cabrera Arroyo – 4:30 hrs

Desglose
Implementación del árbol, códigos, codificación y decodificación	2 hrs
Lectura del archivo de 4 líneas, mapas inversos y pruebas	1 hrs
Construcción de archivos de prueba y validación	30 min
Documentación, README y análisis	1 hr
