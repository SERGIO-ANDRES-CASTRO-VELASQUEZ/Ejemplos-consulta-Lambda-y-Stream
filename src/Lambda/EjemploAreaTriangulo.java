package Lambda;

public class EjemploAreaTriangulo {
    public static void main(String[] args) {

        CalculadorArea areaTriangulo = (b, h) -> (b * h) / 2.0;

        double base = 10.5;
        double altura = 5.0;

        double resultadoArea = areaTriangulo.calcular(base, altura);

        System.out.println("Cálculo del área del triángulo:");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área calculada: " + resultadoArea);

    }
}
