import java.util.Scanner;

public class Ejercicio_087 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int trabajador; // La cantidad de trabajadores
        int horas; // horas trabajadas en cada registro (0-240)
        char repetir;
        String estado, nivel, situacion;
        do {
            do {
                System.out.println("La cantidad de Trabajadores: ");
                trabajador = sc.nextInt();
            } while (trabajador <= 0);
            int valido = 0, rechazado = 0;
            int suma = 0, mayor = 0, menor = 240;
            // proceso
            for (int c = 1; c <= trabajador; c++) {// c es el numero de trabajadores
                int parcial = 0;
                System.out.println("Trabajador " + c + " --- ");
                for (int r = 1; r <= 10; r++) {// r es el numero de registro
                    System.out.println("Horas trabajadas" + r + "(horas) ");
                    horas = sc.nextInt();
                    while (horas < 0 || horas > 240) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (0-240), intente nuevamente");
                        horas = sc.nextInt();
                    }
                    if (horas == 0)
                        System.out.println("Sin asistencia ");
                    if (horas >= 120)
                        estado = "Cumple";
                    else
                        estado = "No cumple";
                    switch (horas / 60) {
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
                    if (horas >= 120) {
                        if (horas >= 180)
                            situacion = "Excelente";
                        else
                            situacion = "Buena";
                    } else {
                        if (horas < 60)
                            situacion = "Deficiente";
                        else
                            situacion = "Regular";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += horas;
                    mayor = Math.max(mayor, horas);
                    menor = Math.min(menor, horas);
                }
                System.out.printf("Parcial trabajador %d :  total %d | promedio %.2f%n ", c, parcial, parcial / 10.0);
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
                    + (promedio < 60 ? "Baja" : promedio < 120 ? "Media" : promedio < 180 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}