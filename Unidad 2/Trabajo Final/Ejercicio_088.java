import java.util.Scanner;

public class Ejercicio_088 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int factura; // cantidad de facturas
        float importe; // importe de cada registro (1-10000) ($)
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do { // Proceso
                System.out.println("Cantidad de Facturas");
                factura = sc.nextInt();
                // Proceso
            } while (factura <= 0);
            int valido = 0, rechazado = 0;
            float suma = 0, mayor = 1, menor = 10000;
            for (int c = 1; c <= factura; c++) { // c es el numero de facturas
                float parcial = 0;
                System.out.println("Factura" + c);
                for (int r = 1; r <= 10; r++) { // r es el numero de registro
                    System.out.println("Importe " + r + " ($) ");
                    importe = sc.nextFloat();
                    while (importe < 1 || importe > 10000) {
                        rechazado++;
                        System.out.println("Los datos don invalidos (1-10000) , intente nuevamente");
                        importe = sc.nextFloat();
                    } // estructuras simples para clasificar el estado nivel y situacion
                    if (importe == 10000)
                        System.out.println("Importe maximo ");
                    if (importe >= 5000)
                        estado = "Alto";
                    else
                        estado = "Bajo";
                    switch ((int) (importe / 2500)) {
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
                    if (importe >= 5000) {
                        if (importe >= 7500) {
                            situacion = "Muy importante";
                        } else
                            situacion = "Importante";
                    } else {
                        if (importe < 2500)
                            situacion = "Menor ";
                        else
                            situacion = "Habitual ";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += importe;
                    mayor = Math.max(mayor, importe);
                    menor = Math.min(menor, importe);
                }
                System.out.printf("Parcial operario %d : total %.2f | promedio %.2f%n", c, parcial, parcial / 10);
                suma += parcial;
            } // Datos de salida
            float promedio = (float) suma / valido;
            System.out.println("EL total procesado " + (valido + rechazado));
            System.out.println("Registros validos" + valido);
            System.out.println("Registros rechazados" + rechazado);
            System.out.printf("El promedio es: %.2f%n ", promedio);
            System.out.printf("El mayor valor: %.2f%n ", mayor);
            System.out.printf("El menor valor : %.2f%n ", menor);
            System.out.println("Clasidicacion final : " +
                    (promedio < 2500 ? "Baja" : promedio < 5000 ? "Media" : promedio < 7500 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N)");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}