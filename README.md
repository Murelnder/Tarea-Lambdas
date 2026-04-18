# Guillen Aviles Eduardo 1180209
# Práctica de Colecciones, Lambdas y Streams en Java

## Descripción del Proyecto
Crear 2 clases que contengan únicamente métodos estáticos. Éstas deberán tener nombres apropiados que indiquen su función. Cada una tendrá los métodos que corresponden dependiendo de la categoría de datos que manipulan (números o cadenas). 
### Requisitos
* Java JDK 8 o superior.

## Lista de Métodos Implementados en orden en el Main:

### Métodos de UtilidadesNumericas
1.  **`El Multiplicador (ArrayList)`**: Multiplica cada elemento de la lista por un factor dado usando `replaceAll()`.
4.  **`Cuadrados Únicos (HashSet)`**: Filtra pares, eleva al cuadrado y elimina duplicados usando `Stream` y `HashSet`.

### Métodos de UtilidadesCadenas
2.  **`filtrarCadenas(ArrayList<String>, char, int)`**: Elimina cadenas por letra inicial o longitud mínima usando `removeIf()`.
3.  **`Conversor de Mayúsculas (ArrayList)`**: Transforma una lista a mayúsculas mediante `map()` y `Collectors.toList()`.
5.  **`Mapa de Longitudes (HashMap)`**: Genera un `HashMap` donde la clave es la palabra y el valor es su longitud.
6.  **`Modificador de Inventario (HashMap)`**: Itera un mapa con `forEach()` aplicando un 10% de descuento visual.
7.  **`Contador de Frecuencias (HashMap)`**: Construye un mapa de frecuencias usando el método `merge()`.
8.  **`Clasificador de Palabras (HashMap)`**: Filtra entradas de un mapa y devuelve una lista de palabras que superan un umbral.
9.  **`Deduplicación de Palabras (HashSet)`**: Divide una frase, filtra por longitud, convierte a minúsculas y elimina duplicados.
10. **`El Tope de Frecuencias (HashMap)`**: Ajusta cualquier valor en el mapa que exceda un máximo `N` usando `replaceAll()`.

### ListaArrayList
Esta clase contiene todos los arraylist utilizados en el código main sin crearlo dentro en el main, estos son los ArrayList, HashMaps y String antes de ser modificados por los métodos estáticos.

## Ejemplo de Salida en Consola

Al ejecutar la clase `Main` corre el programa.