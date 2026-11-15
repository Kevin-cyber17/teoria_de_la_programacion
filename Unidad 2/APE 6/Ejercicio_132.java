import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_132 {
    public static void main(String[] args) {
        final double PI = 3.14159; // Definicion de constante
        final double Factor = 180.0;// Definicion de constante
        // Datos de entrada
        double grados, radianes, promedio, d = 0.0f;
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // para escribir decimales con puntos

        System.out.println("Ingrese un numero");
        grados = scanner.nextFloat();

        // Proceso
        radianes = (float) (grados * PI / Factor);
        if (radianes >= 0) {
            promedio = (grados + radianes) / 2;
            d = radianes - promedio;
            System.out.println("El resultado en radianes es positivo");
        } else {
            promedio = (grados + radianes) / 2;
            d = radianes - promedio;
            System.out.println("El resultado de radianes es negativo");
        }
        // Datos de salida
        System.out.printf("La cantida de grados equivalen a %f radianes%n", radianes);
        System.out.printf("El promedio es %f%n", promedio);
        System.out.printf("La diferencia es de %f%n", d);
        scanner.close();
    }
}
