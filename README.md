Práctica 0: Revisión de Algoritmos y estructuras de Datos

Carmen Sofía Delgado Escobar 
Ismael Cabrera Arroyo
Natalia Agredo Lopez


Descripción
Creamos un sistema que ingresa, busca y elimina pacientes y les otorga una prioridad de acuerdo a la gravedad de su enfermedad. De esta manera, el hospital puede atender a sus pacientes de acuerdo a su urgencia. Implementamos este sistema en una lista ligada ordenada y en un árbol binario de búsqueda para comparar su desempeño en ambas estructuras. 

Sistema Triage
1 Cardiorrespiratorio: paro, shock, hemorragia masiva.
2 Cardiovascular: infarto, insuficiencia cardíaca aguda.
3 Neurológico: derrame, convulsiones, traumatismo.
4 Traumático: fracturas expuestas, quemaduras graves.
5 Abdominal: abdomen agudo, dolor torácico atípico.
6 Metabólico: deshidratación severa, hiperglucemia, crisis asmática.
7 Ortopédico: fracturas cerradas, luxaciones.
8 Infeccioso: neumonía leve, pielonefritis, fiebre alta
9 Gastrointestinal: dolor abdominal leve, vómito.
10 Respiratorio: resfriados comunes, faringitis.


Clase Paciente
Clase que describe al paciente que será el objeto de nuestras implementaciones. En ella se incluyen atributos principales (nombre, padecimiento y prioridad), un constructor y métodos de acceso (getters y setters) y operaciones fundamentales para la implementación (asignaPrioridad, toString, equals y CompareTo). 

Clase NodoBTS
Clase genérica que representa un nodo de un árbol binario de búsqueda. Almacena el dato del nodo, así como indicadores del hijo izquierdo, derecho y del papá. 

Clase BST
La clase BST es una implementación genérica de un árbol binario de búsqueda (Binary Search Tree). En ella se incluyen atributos principales (raíz del árbol y contador de elementos almacenados), constructores y métodos de acceso (getters y setters) para manipular los atributos y operaciones fundamentales (inserta, busca, borra y recorridos inOrden para imprimir todos los elementos en orden). 

Clase Nodo (para Lista) y Clase Lista
Clases genericas que, en el caso de las Listas, almacenan los Nodos, nodos simples que solo tienen un indicador a su derecha y el dato correspondiente.

Clase PriorHos
Clase que implementa las listas ordenadas simples para hacer uso del sistema Triange. En ella se incluye un atributo (Lista de pacientes), constructores y metodos de manipulacion de la lista de pacientes (insert, search, delete, contador de pacientes, asignar al siguiente en ser atendido).

Main
En el main creamos a nuestros hospitales (BST y PriorHos) y primero obtenemos el tiempo que tarda cada estructura en insertar, borrar y buscar un paciente random. Además tenemos un loop donde simulamos la llegada (aprox. 1 cada minuto) y salida de pacientes (aprox. 1 cada 2 minutos) dado un cierto tiempo (este tiempo se puede cambiar, modificando la variable tiempoSimulado). En esta simulación, imprimimos el segundo en el que llega cada paciente y el segundo en el que es atendido. Al final imprimimos el número de pacientes restantes en el hospital y el número de pacientes atendidos. 

GitHub
La clase Persona se usa para ambas estructuras. Para el BST tenemos las clases Nodo, BST y el main, PruebasHospital, donde se ejecutan los experimentos. Para la lista tenemos las clases, IteradorLista, Lista, NodoSLista, PriorHos y el main PruebasHospitalLista.
Repositorio:   

Comparación
La lista muestra un comportamiento más lineal y se vuelve costosa cuando crece n. El árbol binario de búsqueda muestra un comportamiento logarítmico, lo que lo hace mucho más eficiente cuando se manejan volúmenes grandes de datos. La lista puede ser útil en volúmenes de datos pequeños. 

Gráficas

Árbol Binario de Búsqueda

<img width="945" height="445" alt="Screenshot 2025-08-24 at 9 23 25 p m" src="https://github.com/user-attachments/assets/d1cc70ae-8644-4b69-999c-2d5b72eb7dc2" />

Inserta: representada en la línea azul. Se comporta como una función lineal creciente, crece conforme aumentan los datos. Es la operación más lenta y más costosa. 

Busca: representada por la línea naranja. La pendiente es creciente con tramos lineales. 

Borra: representada por la línea verde. Crece de forma constante y de manera lineal conforme aumenta n. Es la operación más rápida y menos costosa. 



Listas Ordenadas

<img width="937" height="335" alt="Screenshot 2025-08-24 at 9 23 33 p m" src="https://github.com/user-attachments/assets/d8d39295-c228-4df8-8f87-2b5ca3438f42" />

Inserta: representada en la línea azul. Nuestra función inserta crece cada vez más entre más avanzamos, lo cual hace sentido por tener que buscar entre más opciones la posición en la que tiene que estar de acuerdo a la prioridad.

Busca: representada por la línea amarilla. Nuestra función aumenta gradualmente y la tendencia es creciente. Mientras más crece la estructura, más tarda en encontrar un elemento.

Borra: representada por la línea verde. Nuestra función borra crece a la par de “Busca” con ligeras fluctuaciones, hace sentido ya que ambos hacen una búsqueda especifica, solo que “Borra” toma al paciente y o elimina.


Tiempo dedicado (desglosado)

Mely 
Total: 11 hrs
4 hrs: implementación de los códigos NodoBST y BST. 
6 hrs: main para implementar las operaciones (busca, inserta y borra), poner el cronómetro para medir el tiempo de cada operación en el BST y crear un loop para simular la entrada y llegada de pacientes. Además, ajustar las variables para poder hacer la gráfica. 
1 hr: documentar las clases de BST y describir cada una de ellas en este documento.

Ismael
Total: 8 hrs
5 hrs: implementacion de los codigos NodoSLista, Lista, PriorHos y Paciente
3 hrs: main para implementar las operaciones (insert, search y delete), medir tiempos de operacion, y hacer las graficas correspondientes.
