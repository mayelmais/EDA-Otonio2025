Practica 3: Recursion
Agredo Lopez Natalia                213619
Cabrera Arroyo Ismael         217632
Descripción: creamos un sistema que, recurriendo a un archivo de texto para tomar sus datos, construye y recorre árboles binarios,que representan rutas de un centro de distribución de correos de México, de dos maneras distintas, recurriendo a: 1) pilas, y 2)recursividad.
Clases: 
NodoDoble: Clase que genera nodos que reconocen al nodo ligado por el lado derecho (siguiente), pero también al izquierdo (anterior).
Pila: Clase que implementa estructura que sigue el principio de LIFO/FIFO(First In, First Out). 
ExcepcionColeccionVacia: Clase que arroja la pila en caso de que quiera manipular elementos inexistentes en ella.
ABinBus: Clase que representa al árbol binario de búsqueda guardando su raíz y sus ramificaciones. Incluimos en ella algunos métodos extra que recorren en distinto orden al arbol.
ArbolPila: Clase que recorre árbol binario auxiliándose de dos pilas para guardar el recorrido y los nodos que le falta recorrer.
ArbolRecursivo: Clase que recorre árbol binario por medio de recursividad.
        Los dos anteriores tienen como atributo un ABinBus, que es su árbol binario.
PracticaDos: Clase que prueba tanto la implementación de la clase ArbolPila como el ArbolRecursivo. Lee un archivo con árboles de diferentes dimensiones de los cuales describira con: ruta, peso total y número de calles que visitó.


Tiempo dedicado:
Ismael Cabrera Arroyo: 2 horas: investigando e implementando el árbol binario, pila, y readme.


Natalia Agredo López: 5 horas. Hora y media implementando la clase Pila y NodoDoble, una hora para ABinBus, hora y media para ArbolPila y media hora para la redacción del README.