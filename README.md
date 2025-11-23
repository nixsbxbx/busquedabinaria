Busqueda Binaria

El programa BusquedaBinaria lee una lista de números ordenados desde un archivo, toma un valor específico a buscar que indica el usuario, aplica el algoritmo de búsqueda binaria para localizarlo y guarda el resultado en un archivo de salida.

Metodo
    Requiere una lista ordenada
    Se tomaran dos indices: inicio y fin
    Se calcula el punto medio
    Se compara: -Si arr[medio] == valor, lo encontro
                -Si arr[medio] < valor, buscar a la derecha
                -Si arr[medio] > vslor, buscar a la izquierda
    Se repite mientras inicio < = fin
    Si no se encuentra, se devuelve un -1

Explicacion del programa
    Paso 1: Se ejecuta el // Método principal del proceso // en el cual se pedirá al usuario que ingrese el nombre del 
    archivo de entrada que contiene los datos y el nombre del archivo de salida donde se almacenarán los resultados de 
    la búsqueda.
    Paso 2: El archivo de entrada se dirige al método // Leer archivo y regresar lista de enteros //. En este paso, el 
    programa abre el archivo ubicado en C:\archivos\, lee la primera línea y la interpreta como una lista de números 
    enteros ya ordenados. Estos números se convierten en una lista y posteriormente en un arreglo. Si ocurre algún error 
    al leer el archivo, se muestra un mensaje de error.
    Paso 3: El mismo archivo de entrada se dirige al método // Leer el valor a buscar //. Aquí el programa ignora la 
    primera línea y toma la segunda línea como el número entero que se desea localizar dentro de la lista.
    Paso 4:Con el arreglo de números y el valor a buscar, el programa ejecuta el método // Búsqueda Binaria //. Este 
    algoritmo divide repetidamente el arreglo en mitades para localizar el valor:
        - Si el valor buscado coincide con el elemento central, devuelve la posición.
        - Si el valor buscado es mayor, se busca en la mitad derecha.
        - Si es menor, se busca en la mitad izquierda.
        - Si no se encuentra, devuelve -1.
    Paso 5:
    El resultado obtenido se envía al método // Guardar resultado //.
        - Si el valor no se encuentra en la lista, se escribe un mensaje de error
        - Si el valor sí se encuentra, se escribe: “El valor X se encuentra en la posición: .”
    Paso 6: Finalmente, el programa regresa al // Método principal del proceso // y muestra en consola un mensaje 
    indicando que la búsqueda se completó y el archivo fue guardado con éxito. En caso de error en cualquier parte del 
    proceso, se muestra un mensaje de error correspondiente.