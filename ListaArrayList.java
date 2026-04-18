import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;

public class ListaArrayList {
    static String[] lista_vector = { "Manzana", "Pera", "Uva", "Arándano", "Sol",
            "Luna", "Electrodoméstico", "IA", "Programación", "Java", "preparatoria" };
    static Random rnd = new Random();

    public static ArrayList<Integer> numeros() {
        ArrayList<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            numeros.add(rnd.nextInt(10) + 1);
        }
        return numeros;
    }

    public static ArrayList<Integer> cuadradosUnicos() {
        ArrayList<Integer> cuadradosUnicos = new ArrayList<>(
                Arrays.asList(2, 3, 4, 4, 7, 1, 8, 8, 9, 6, 6, 7, 10, 10, 3, 5));
        return cuadradosUnicos;
    }

    public static ArrayList<String> listaPalabrasSinFiltro() {
        ArrayList<String> lista = new ArrayList<>();
        for (int i = 0; i < lista_vector.length; i++) {
            lista.add(lista_vector[i]);
        }
        return lista;
    }

    public static ArrayList<String> listaGeneral() {
        ArrayList<String> listaPalabras = new ArrayList<>();
        String[] lista_vector = { "internet", "bingo", "uva", "par", "sol",
                "winner", "saldo", "ia", "color", "java", "computadora" };
        for (int i = 0; i < lista_vector.length; i++) {
            listaPalabras.add(lista_vector[i]);
        }
        return listaPalabras;
    }

    public static HashMap<String, Double> listaProductos() {
        HashMap<String, Double> listaProductos = new HashMap<>();
        String[] vectorProductos = { "Audífonos", "Mouse Pad", "Cargador USB", "Funda Tablet", "Cable HDMI" };
        double precio = 0;
        double precio2Decimales = 0;
        for (int i = 0; i < vectorProductos.length; i++) {
            precio = rnd.nextDouble(40) + 10;
            precio2Decimales = Math.round(precio * 100);
            listaProductos.put(vectorProductos[i], precio2Decimales / 100);
        }
        return listaProductos;
    }

    public static ArrayList<String> palabrasRepitidas() {
        ArrayList<String> palabrasRepitidas = new ArrayList<>();
        String[] vectorPalabras = { "sol", "mar", "sol", "uva", "mar", "paz", "sol", "uva", "mar", "pan", "red",
                "paz", "paz" };
        for (int i = 0; i < vectorPalabras.length; i++) {
            palabrasRepitidas.add(vectorPalabras[i]);
        }
        return palabrasRepitidas;
    }

    public static String frase() {
        String frase = ("SEE THE CHILD. HE IS PALE AND THIN, HE WEARS A THIN AND RAGGED LINEN SHIRT. HE STOKES\n" +
                "THE SCULLERY FIRE. OUTSIDE LIE DARK TURNED FIELDS WITH RAGS OF SNOW AND DARKER WOODS\n" +
                "BEYOND THAT HARBOR YET A FEW LAST WOLVES. HIS FOLK ARE KNOWN FOR HEWERS OF WOOD AND\n" +
                "DRAWERS OF WATER BUT IN TRUTH HIS FATHER HAS BEEN A SCHOOLMASTER. HE LIES IN DRINK, HE\n" +
                "QUOTES FROM POETS WHOSE NAMES ARE NOW LOST. THE BOY CROUCHES BY THE FIRE AND WATCHES\n" +
                "HIM.\n");
        return frase;
    }

    public static HashMap<String, Integer> tope() {
        HashMap<String, Integer> lista = new HashMap<>();
        for (int i = 0; i < lista_vector.length; i++) {
            lista.put(lista_vector[i], rnd.nextInt(20) + 1);
        }
        return lista;

    }
}
