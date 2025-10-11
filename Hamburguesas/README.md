Práctica 3: Memoización y Programación Dinámica

Ismael Cabrera Arroyo
Natalia Agrado Lopez

Creamos un algoritmo que resuelva el problema de comer la mayor cantidad de hambuerguesas de dos distintos tipos en un tiempo determinado. Hicimos tres casos de dicho algoritmo. Un caso recursivo sin memoizacion, un recursivo con memoizacion, y uno ultimo iterativo. 

Clase RecursivoSinMemo:
  Esta clase implementa el primer caso, usa un constructor con el tiempo m y tiempo n de las hamburguesas, y el tiempo t que tenemos para 
  consumirlas. Tiene su propio main en donde probamos su solucion, regresa el total de hamburguesas consumidas, el total de tipo m, el 
  total de tipo n, y si sobra tiempo, añade ese tiempo como cuarto elemento del resultado.

Clase RecursivoConMemo:
  Esta clase implementa el segundo caso, usa un constructor con el tiempo m y tiempo n de las hamburguesas, y el tiempo t que tenemos para 
  consumirlas. Tiene su propio main en donde probamos su solucion, regresa el total de hamburguesas consumidas, el total de tipo m, el 
  total de tipo n, y si sobra tiempo, añade ese tiempo como cuarto elemento del resultado.

Clase IterativoDP:
  Esta clase implementa el ultimo caso, al igual que las anteriores, usa un constructor con el tiempo m y tiempo n de las hamburguesas, y 
  el tiempo t que tenemos para consumirlas. Tiene su propio main en donde probamos su solucion, regresa el total de hamburguesas 
  consumidas, el total de tipo m, el total de tipo n, y si sobra tiempo, añade ese tiempo como cuarto elemento del resultado.

Clase MedidorTiempo:
  Clase que mide los tiempos de cada caso, con los valores de tiempo de prueba del archivo de texto.

Archivo de texto: tu archivo debe llamarse hamburguesas(.txt) <- formato: archivo de texto

Por los resultados, podemos concluir que el metodo recursivo sin memoizacion, es la mejor opcion para casos de muy poco tiempo, pero entre mayor sea, el tiempo de ejecucion crecera exponencialmente. El metodo de recursion con memoizacion y el iterativo se comportan de manera similar: ambos inician tardando mucho tiempo, pero conforme incrementas el tiempo, estos se hacen mas eficientes, la diferencia es que el metodo iterativo es ligeramente mas eficiente que el de memoizacion.

Ismael Cabrera Arroyo: 3:30 horas
2:30 horas implementando la recursion con y sin memoizacion
1 hora implementando el medidor, README, y lector de archivo a metodos.

Natalia Agredo Lopez: 3 horas
2 horas implementando la clase iterativa
1 hora implementando el medidor, y el README.md .
