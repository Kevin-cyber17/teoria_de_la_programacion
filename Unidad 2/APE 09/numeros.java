import java.util.Locale;
import java.util.Scanner;

public class numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        String entrada, nortesur, esteoeste;
        double x, y, radio, Angulorad, Angulogrados = 0.0f;

        // Proceso
        /*
         * System.out.println("Ingrese las coordenadas con el formato (x,y) ");
         * System.out.println("Presione s para salir del programa ");
         */
        while (true) {
            System.out.println("Ingrese las coordenadas (x, y ) o salir ");
            entrada = sc.next(); // Lee la entrada como texto
            // Validacion de que lea los numero y no ingrese una letra
            boolean esNumero = true;
            for (int i = 0; i < entrada.length(); i++) {
                char c = entrada.charAt(i);
                // Permitir los numeros punto y signo negativo
                if ((c < '0' || c > '9') && c != '.' && c != '-') {
                    esNumero = false;
                    break;
                }
            }
            if (!esNumero) {
                System.out.println("Programa finalizado");
                break;
            }
            // Leer (x,y);
            x = Double.parseDouble(entrada);
            y = sc.nextDouble();
            // Calcular el radio
            radio = Math.sqrt((x * x) + (y * y));
            // Calcular el angulo sacando el resultado en radianes y luego convertirlo a
            // grados
            Angulorad = Math.atan2(Math.abs(x), Math.abs(y));
            Angulogrados = Angulorad * (180 / Math.PI);
            // El rumbo de las coordenadas
            nortesur = "N";
            if (y < 0) {
                nortesur = "S";
            }
            esteoeste = "E";
            if (x < 0) {
                esteoeste = "O";
            }
            // Datos de salida
            if (x == 0 && y == 0) {
                System.out.println("Coordenada geografica : (0.00 ; origen) ");
            } else
                System.out.printf("Coordenada geografica : (%.2f : %s  %.2f° %s )%n ", radio, nortesur, Angulogrados,
                        esteoeste);
        }
        sc.close();
    }
}
