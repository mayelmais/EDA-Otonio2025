Práctica 1: Tablas de Hash
Cabrera Arroyo Ismael 
Agredo Lopez Natalia 
Descripción: Creamos un sistema que almacena laboratorios de pacientes por dos formas: un arreglo lineal (Arraylist), y tablas Hash. Cada método debe ser capaz de leer archivos de texto con los laboratorios de los pacientes, leer la información y transformarla de tal forma que por los métodos previamente implementados podamos dar de alta pacientes y contar resultados de laboratorios idénticos.


Clase PacienteLab:
Clase que describe al paciente que es el objeto de nuestra implementacion de tabla hash. Usa un constructor de su clave de paciente, y una cadena con sus resultados de laboratorio, una cadena de 10 numeros separados por un tab.

Clase ArregloLineal:
Clase que implementa un arreglo lineal (ArrayList) para la insercion y busqueda de pacientes idénticos, no por clave, sino por su cadena de resultados de laboratorio.

Clase TablaHash: Clase que implementa una HashTable para la busqueda e insercion de un paciente de laboratorio. Usa una funcion hashcode() en la cual, con base en sus resultados del lab, de la un hashcode unico que nos ayuda a hacer las busquedas de forma mas eficiente.

Clase PruebaLabLineal:
Clase que prueba la implementacion de un ArrayList para hacer inserciones y busqueda. Usamos diferentes tamaños de arreglos y un archivo de texto con un numeros total de pacientes que vamos a probar, y las cadenas de resultados.

Clase PruebaLabHash: 
Clase que prueba la implementacion de una HashTable para hacer inserciones y busqueda. Usamos diferentes tamaños de arreglos y un archivo de texto con un numeros total de pacientes que vamos a probar, y las cadenas de resultados.

Comparacion:
ArrayList

[https://github.com/mayelmais/EDA-Otonio2025/blob/3c96373b86960121663c5b26988c93915ac9b6d7/Captura%20de%20pantalla%202025-09-12%20170139.png
Captura de pantalla 2025-09-12 170139.png](https://github.com/mayelmais/EDA-Otonio2025/blob/778da73a8ba9b2dbb3d01952c748bef69ec10469/Captura%20de%20pantalla%202025-09-12%20170139.png)

HashTable:

https://github.com/mayelmais/EDA-Otonio2025/blob/778da73a8ba9b2dbb3d01952c748bef69ec10469/Captura%20de%20pantalla%202025-09-12%20170150.png












Como podemos notar en las graficas, la inserción fue mucho mas rapida en el ArrayList que en la HashTable, pero la búsqueda fue notablemente más rapida en la HashTable que en el ArrayList de 440 a 1 aprox.
Esto nos hace pensar en que la decision de usar cierta estructura de datos sobre otra depende de nuestras necesidades, y usos. 
Por ejemplo, si solo nos importa insertar pacientes, nos conviene usar un ArrayList, pero si necesitamos hacer busquedas constantes, como lo es el caso, nos sirve mas una HashTable.

Tiempo dedicado:

Ismael Cabrera Arroyo: 6 horas
2 horas implementando al paciente y arreglo lineal.
3 horas implementando la HashTable
1 hora con toques finales, gráficas y readme.

Natalia Agredo López: 3:30 horas
1 hora implementando al paciente.
2 horas implementando PruebaLabLineal y PruebaLabHash
30 minutos con toques finales y readme.


