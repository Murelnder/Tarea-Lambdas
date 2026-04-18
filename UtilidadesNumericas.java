import java.util.*;
import java.util.stream.Collectors;

public class UtilidadesNumericas {
    public static ArrayList<Integer> multiplicador(ArrayList<Integer> lista, int factor) {
        lista.replaceAll(n -> factorial(n));

        return lista;
    }

    public static int factorial(int x) {
        int resultado = 1;
        for (int i = 1; i <= x; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static HashSet<Integer> cuadradosUnicos(ArrayList<Integer> dupliacados) {
        if (dupliacados == null) {
            return new HashSet<>();
        }
        return dupliacados.stream().filter(n -> n % 2 == 0).map(n -> n * n)
                .collect(Collectors.toCollection(HashSet::new));
    }

}
