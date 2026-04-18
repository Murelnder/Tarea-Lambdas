import java.util.*;

public class Main {
    static ArrayList<Integer> datosFactor;
    static ArrayList<String> listaMayuscula;
    static ArrayList<String> listaPalabrasRepetidas;
    static HashMap<String, Double> productosDescuento;
    static HashMap<String, Integer> palabrasFrecuencia;
    static int cantiPalabras = 3;
    static HashSet<String> fraseModificada;

    public static void main(String[] args) {
        ArrayList<Integer> numeros = ListaArrayList.numeros();
        ArrayList<Integer> cuadradosUnicos = ListaArrayList.cuadradosUnicos();
        ArrayList<String> listaPalabras1 = ListaArrayList.listaPalabrasSinFiltro();
        ArrayList<String> listaGeneral = ListaArrayList.listaGeneral();
        HashMap<String, Double> listaProductos = ListaArrayList.listaProductos();
        ArrayList<String> listaPalabras2 = ListaArrayList.palabrasRepitidas();
        String frase = ListaArrayList.frase();
        HashMap<String, Integer> topeFrecuenca = ListaArrayList.tope();

        /* 1. El Multiplicador (ArrayList) */
        System.out.println("1).Método: Multiplicador(ArrayList):\nArrayList sin calcular el factor:");
        numeros.forEach(System.out::println);
        datosFactor = UtilidadesNumericas.multiplicador(numeros, 5);
        System.out.println("\nValores despues de calcular el factor:");
        datosFactor.forEach(System.out::println);

        /* 2. El Filtro Selectivo (ArrayList) */
        System.out.println("\n2).Método: Filtro Selectivo(ArrayList):\nArrayList sin filtrar:");
        listaPalabras1.forEach(System.out::println);
        UtilidadesCadenas.filtroSelectivo(listaPalabras1, 'P', 3);
        System.out.println("\nArrayList despues de filtrar:");
        listaPalabras1.forEach(System.out::println);

        /* 3. Conversor de Mayúsculas (ArrayList) */
        System.out.println("\n3).Método:Conversor de Mayúsculas:\nArrayList sin modificar:");
        listaGeneral.forEach(System.out::println);
        listaMayuscula = UtilidadesCadenas.mayusculas(listaGeneral);
        System.out.println("\nArrayList despues de modificar");
        listaMayuscula.forEach(System.out::println);

        /* 4. Cuadrados Únicos (HashSet) */
        System.out.println("\n4).Método: Cuadrados Unicos:\nValores sin modificar:");
        cuadradosUnicos.forEach(System.out::println);
        HashSet<Integer> resultado = UtilidadesNumericas.cuadradosUnicos(cuadradosUnicos);
        System.out.println("\nValores Modificados:" + resultado + "\n");

        /* 5. Mapa de Longitudes (HashMap) */
        System.out.println("\n5).Método:Mapa de Longitudes:\nArrayList normal:");
        listaGeneral.forEach(System.out::println);
        HashMap<String, Integer> listaLongitud = UtilidadesCadenas.longitudes(listaGeneral);
        System.out.println("\nArrayList con su longitud:" + listaLongitud);

        /* 6. Modificador de Inventario (HashMap) */
        System.out.println("\n6).Método:Modificador de Inventario:\nHashMap sin modificar:");
        System.out.println(listaProductos);
        productosDescuento = UtilidadesCadenas.inventario(listaProductos);
        System.out.println("\nProductos con el %10 descuento:\n" + productosDescuento);

        /* 7. Contador de Frecuencias (HashMap) */
        System.out.println("\n7).Método:Contador de Frecuencias (HashMap)\nArrayList sin modificar:");
        listaPalabras2.forEach(System.out::println);
        palabrasFrecuencia = UtilidadesCadenas.freceuncia(listaPalabras2);
        System.out.println("\nFrecuencias de palabras:" + palabrasFrecuencia);

        /* 8. Clasificador de Palabras (HashMap) */
        System.out.println("\n8).Método:Clasificador de Palabras (HashMap)\nHashMap sin modificar:");
        System.out.println(palabrasFrecuencia);
        listaPalabrasRepetidas = UtilidadesCadenas.clasificadorPalabras(palabrasFrecuencia, cantiPalabras);
        System.out.println("\nPalabras con frecuencia mínima de:" + cantiPalabras);
        listaPalabrasRepetidas.forEach(System.out::println);

        /* 9. Deduplicación de Palabras (HashSet) */
        System.out
                .println("\n9).Método:Deduplicación de Palabras (HashSet)\nFrase, párrafo 1 de Cormac Mccarthy:");
        System.out.println(frase);
        fraseModificada = UtilidadesCadenas.duduplicacionPalabras(frase, 5);
        System.out.println("Frase modificada:\n" + fraseModificada);

        /* 10. El Tope de Frecuencias (HashMap) */
        System.out.println("\n10).Método:Tope de Frecuencias (HashMap)\nPalabras y sus frecuencias:");
        System.out.println(topeFrecuenca);
        UtilidadesCadenas.topeFreceuncias(topeFrecuenca, 8);
        System.out.println("\nModificacion:\n" + topeFrecuenca);
    }
}