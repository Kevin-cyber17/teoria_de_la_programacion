import java.util.Scanner;

public class Ejercicio_085 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int participantes; // la cantidad de participantes
        int puntuacion; // puntuacion en cada registro en puntos (0-500)
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do {
                System.out.println("La cantidad de Participantes: ");
                participantes = sc.nextInt();
            } while (participantes <= 0);
            int valido = 0, rechazado = 0;
            int suma = 0, mayor = 0, menor = 500;
            // proceso
            for (int c = 1; c <= participantes; c++) {// c es el numero de participantes
                int parcial = 0;
                System.out.println("Participantes " + c + " --- ");
                for (int r = 1; r <= 10; r++) {// r es el numero de registro
                    System.out.println("Puntuacion" + r + "(puntos) ");
                    puntuacion = sc.nextInt();
                    while (puntuacion < 0 || puntuacion > 500) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (0-500), intente nuevamente");
                        puntuacion = sc.nextInt();
                    }
                    if (puntuacion == 0)
                        System.out.println("Sin puntos ");
                    if (puntuacion >= 250)
                        estado = "Clasifica";
                    else
                        estado = "No clasifica";
                    switch (puntuacion / 125) {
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
                    if (puntuacion >= 250) {
                        if (puntuacion >= 375)
                            situacion = "Elite";
                        else
                            situacion = "Competitivo";
                    } else {
                        if (puntuacion < 125)
                            situacion = "Principiante";
                        else
                            situacion = "Intermedio";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += puntuacion;
                    mayor = Math.max(mayor, puntuacion);
                    menor = Math.min(menor, puntuacion);
                }
                System.out.printf("Parcial participante %d :  total %d | promedio %.2f%n ", c, parcial, parcial / 10.0);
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
                    + (promedio < 125 ? "Baja" : promedio < 250 ? "Media" : promedio < 375 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}