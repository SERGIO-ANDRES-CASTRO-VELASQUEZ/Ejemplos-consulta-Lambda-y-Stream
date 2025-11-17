package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EjemploMapMayusculas {

    public static void main(String[] args) {

        System.out.println("--- Ejemplo (b): Nombres a Mayúsculas ---");
        List<String> nombres = Arrays.asList("ana", "pedro", "luis", "ximeNa");

        List<String> nombresMayusculas = nombres.stream()
                .map(nombre -> nombre.toUpperCase())
                .collect(Collectors.toList());

        System.out.println(nombresMayusculas);
    }
}
