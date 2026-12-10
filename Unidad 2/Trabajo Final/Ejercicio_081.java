import java.util.Scanner;

public class Ejercicio_081 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int conductor; // cantidad de conductores
        float d; // distacia de cada registro
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do { // Proceso
                System.out.println("Cantidad de conductores");
                conductor = sc.nextInt();
                // Proceso
            } while (conductor <= 0);
            int valido = 0, rechazado = 0;
            float suma = 0, mayor = 1, menor = 500;
            for (int c = 1; c <= conductor; c++) { // c es el numero de conductores
                float parcial = 0;
                System.out.println("Conductor" + c);
                for (int r = 1; r <= 10; r++) { // r es el numero de registro
                    System.out.println("Distancia " + r + " Km ");
                    d = sc.nextFloat();
                    while (d < 1 || d > 500) {
                        rechazado++;
                        System.out.println("Los datos don invalidos (1-500) , intente nuevamente");
                        d = sc.nextFloat();
                    } // estructuras simples para clasificar el estado nivel y situacion
                    if (d == 500)
                        System.out.println("Distancia maxima");
                    if (d >= 250)
                        estado = "Largo";
                    else
                        estado = "Corto";
                    switch ((int) (d / 125)) {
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
                            break;
                    }
                    if (d >= 250) {
                        if (d >= 375) {
                            situacion = "Muy largo";
                        } else
                            situacion = "Largo";
                    } else {
                        if (d < 125)
                            situacion = "Muy corto";
                        else
                            situacion = "Corto";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += d;
                    mayor = Math.max(mayor, d);
                    menor = Math.min(menor, d);
                }
                System.out.printf("Parcial operario %d : total %.2f | promedio %.2f%n", c, parcial, parcial / 10);
                suma += parcial;
            } // Datos de salida
            float promedio = suma / valido;
            System.out.println("EL total procesado " + (valido + rechazado));
            System.out.println("Registros validos" + valido);
            System.out.println("Registros rechazados" + rechazado);
            System.out.printf("El promedio es: %.2f%n ", promedio);
            System.out.printf("El mayor valor: %.2f%n ", mayor);
            System.out.printf("El menor valor : %.2f%n ", menor);
            System.out.println("Clasificacion final : " +
                    (promedio < 125 ? "Baja" : promedio < 250 ? "Media" : promedio < 375 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N)");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}