package Stream;

import java.util.Arrays;
import java.util.List;

public class EjemploReduceSuma {

    public static void main(String[] args) {

        System.out.println("--- Ejemplo (c): Suma con reduce() ---");
        List<Integer> listaParaSuma = Arrays.asList(5, 10, 15, 20);

        int sumaTotal = listaParaSuma.stream()
                .reduce(0, (acumulador, numero) -> acumulador + numero);

        System.out.println("La suma total es: " + sumaTotal);
    }
}
