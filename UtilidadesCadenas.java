import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.*;

public class UtilidadesCadenas {
    public static ArrayList<String> filtroSelectivo(ArrayList<String> lista, char letra, int longitud) {
        lista.removeIf(n -> (n.length() <= longitud) || n.startsWith(String.valueOf(letra)));
        return lista;
    }

    public static ArrayList<String> mayusculas(ArrayList<String> lista) {
        ArrayList<String> nueva_lista = new ArrayList<>(lista.stream().map(String::toUpperCase).toList());
        return nueva_lista;
    }

    public static HashMap<String, Integer> longitudes(ArrayList<String> listaPalabras) {
        HashMap<String, Integer> listaNueva = listaPalabras.stream().collect(
                Collectors.toMap(c -> c, c -> c.length(), (currentValue, newValue) -> currentValue, HashMap::new));
        return listaNueva;
    }

    public static HashMap<String, Double> inventario(HashMap<String, Double> inv) {
        HashMap<String, Double> nuevoInventario = new HashMap<>();
        BiConsumer<String, Double> invDescuento = (nombre, precio) -> {
            Double precioDesceunto = precio * 0.9;
            nuevoInventario.put(nombre, precioDesceunto);
        };
        inv.forEach(invDescuento);
        return nuevoInventario;
    }

    public static HashMap<String, Integer> freceuncia(ArrayList<String> lista) {
        HashMap<String, Integer> lista_nueva = new HashMap<>();
        lista.forEach(repitida -> {
            lista_nueva.merge(repitida, 1, (valorAcutal, valorNuevo) -> valorAcutal + valorNuevo);
        });
        ;
        return lista_nueva;
    }

    public static ArrayList<String> clasificadorPalabras(HashMap<String, Integer> lista, int num) {
        ArrayList<String> lista_nueva = lista.entrySet().stream().filter(n -> n.getValue() >= num)
                .map(Map.Entry::getKey).collect(Collectors.toCollection(ArrayList::new));
        return lista_nueva;
    }

    public static HashSet<String> duduplicacionPalabras(String frase, int canti) {
        return Arrays.stream(frase.split("\\s+")).filter(palabra -> palabra.length() >= canti).map(String::toLowerCase)
                .collect(Collectors.toCollection(HashSet::new));
    }

    public static void topeFreceuncias(HashMap<String, Integer> lista, int tope) {
        lista.replaceAll((palabras, frecuencia) -> frecuencia > tope ? tope : frecuencia);
    }
}