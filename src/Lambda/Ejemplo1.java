package Lambda;

@FunctionalInterface
interface MiOperacionMatematica {
    int calcular(int a, int b);
}
@FunctionalInterface
interface MiImpresora {
    void imprimir(String mensaje);
}

@FunctionalInterface
interface MiProveedorDeSaludo {
    String obtenerSaludo();
}

public class Ejemplo1 {

    public static void main(String[] args) {

        // EJEMPLO 1: Dos parámetros, cuerpo de una línea (retorno implícito)
        MiOperacionMatematica sumar = (a, b) -> a + b;
        System.out.println("Resultado Ejemplo 1 (suma): " + sumar.calcular(10, 5));

        // EJEMPLO 2: Un parámetro (paréntesis opcionales), cuerpo de una línea
        MiImpresora impresora = s -> System.out.println("Mensaje Ejemplo 2: " + s);
        impresora.imprimir("Hola desde una lambda");

        // EJEMPLO 3: Sin parámetros, cuerpo de múltiples líneas (requiere llaves y 'return')
        MiProveedorDeSaludo saludoComplejo = () -> {
            String parte1 = "Hola";
            String parte2 = "Mundo (desde múltiples líneas)";
            return parte1 + " " + parte2;
        };
        System.out.println("Resultado Ejemplo 3: " + saludoComplejo.obtenerSaludo());
    }
}


