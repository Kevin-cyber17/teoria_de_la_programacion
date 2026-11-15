import java.util.Locale;
import java.util.Scanner;

public class Nota_final {
    // Declaracion de constantes
    public static void main(String[] args) {
        final double Ev_individual = 0.30;
        final double Ev_grupal = 0.30;
        final double Ev_final = 0.40;
        final double Nota_Minima = 0;
        final double Nota_Max = 10;
        final double Min_aprobado = 7.0;
        // Datos de entrada
        double nota_individual, nota_grupal, nota_final, Nt_final;
        String Nivel, Resultado;
        boolean datos_validos;

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // decimales con puntos

        System.out.print("Ingrese la evaluacion individual (0-10): ");
        nota_individual = scanner.nextDouble();
        System.out.print("Ingrese la evaluacion grupal (0-10)");
        nota_grupal = scanner.nextDouble();
        System.out.print("Ingrese la evaluacion final (0-10)");
        nota_final = scanner.nextDouble();

        datos_validos = (nota_individual >= Nota_Minima && nota_individual <= Nota_Max) &&
                (nota_grupal >= Nota_Minima && nota_grupal <= Nota_Max) &&
                (nota_final >= Nota_Minima && nota_final <= Nota_Max);
        if (!datos_validos) {
            System.out.println("Error las calificaciones no pueden ser menores a 0 y mayores a 10");
        } else {
            Nt_final = (nota_individual * Ev_individual + nota_grupal * Ev_grupal + nota_final * Ev_final);
            if (Nt_final >= 9.00) {
                Nivel = "Excelente";
            } else if (Nt_final >= 8.00) {
                Nivel = "Muy bueno";
            } else if (Nt_final >= 7.00) {
                Nivel = "Bueno";
            } else if (Nt_final >= 5.00) {
                Nivel = "Regular";
            } else {
                Nivel = "Deficiente";
            }
            if (Nt_final >= Min_aprobado) {
                Resultado = "Aprobado";
            } else {
                Resultado = "Reprobado";
            }
            // Datos de salida
            System.out.printf(Locale.US, "La evaluacion individual: %.2f%n", nota_individual);
            System.out.printf(Locale.US, "La evaluacion grupal: %.2f%n", nota_grupal);
            System.out.printf(Locale.US, "La evaluacion final: %.2f%n", nota_final);
            System.out.printf(Locale.US, "El promedio ponderado: %.2f%n", Nt_final);
            System.out.println("El desempeño es: " + Nivel);
            System.out.println("El resultado es " + Resultado);

            if (Nt_final >= 9) {
                System.out.println("!Felicitaciones Rendimiento sobresaliente");
            }
            if (Nt_final < 7) {
                System.out.println("El estudiante requiere refuerzo academico ");
            }
        }
        scanner.close();
    }
}
