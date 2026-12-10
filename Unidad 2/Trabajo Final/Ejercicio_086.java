import java.util.Scanner;

public class Ejercicio_086 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int huesped; // La cantidad de huespedes
        int reservado; // las noches reservadas en cada registro (1-30)
        char repetir;
        String estado, nivel, situacion;
        do {
            do {
                System.out.println("La cantidad de Huespedes: ");
                huesped = sc.nextInt();
            } while (huesped <= 0);
            int valido = 0, rechazado = 0;
            int suma = 0, mayor = 1, menor = 30;
            // proceso
            for (int c = 1; c <= huesped; c++) {// c es el numero de huespedes
                int parcial = 0;
                System.out.println("Huesped " + c + " --- ");
                for (int r = 1; r <= 10; r++) {// r es el numero de registro
                    System.out.println("Noches reservadas" + r + "(noches) ");
                    reservado = sc.nextInt();
                    while (reservado < 1 || reservado > 30) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (1-30), intente nuevamente");
                        reservado = sc.nextInt();
                    }
                    if (reservado == 30)
                        System.out.println("Reservacion maxima ");
                    if (reservado >= 16)
                        estado = "Largo";
                    else
                        estado = "Corta";
                    switch (reservado / 8) {
                        case 0:
                            nivel = "Baja";
                            break;
                        case 1:
                            nivel = "Media";
                            break;
                        case 2:
                            nivel = "Alta";
                            break;
                        default:
                            nivel = "Muy alta";
                    }
                    if (reservado >= 16) {
                        if (reservado >= 24)
                            situacion = "Reservacion extendida";
                        else
                            situacion = "Reservacion prolongada";
                    } else {
                        if (reservado < 8)
                            situacion = "Reservado breve";
                        else
                            situacion = "Reservado normal";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += reservado;
                    mayor = Math.max(mayor, reservado);
                    menor = Math.min(menor, reservado);
                }
                System.out.printf("Parcial huesped %d :  total %d | promedio %.2f%n ", c, parcial, parcial / 10.0);
                suma += parcial;
            }
            float promedio = (float) suma / valido;
            // Datos de salida
            System.out.println("El total procesado " + (valido + rechazado));
            System.out.println("Registros validos " + valido);
            System.out.println("Registros rechazados " + rechazado);
            System.out.printf("El promedio: %.2f%n ", promedio);
            System.out.println("El mayor valor: " + mayor);
            System.out.println("El menor valor: " + menor);
            System.out.println("Clasificacion final: "
                    + (promedio < 8 ? "Baja" : promedio < 16 ? "Media" : promedio < 24 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}