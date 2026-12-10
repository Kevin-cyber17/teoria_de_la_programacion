import java.util.Scanner;

public class Ejercicio_083 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int medidor; // la cantidad de medidores
        float consumo; // el cosumo en cada registro (0-1000)
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do {
                System.out.println("La cantidad de medidores: ");
                medidor = sc.nextInt();
            } while (medidor <= 0);
            int valido = 0, rechazado = 0;
            float suma = 0, mayor = 1, menor = 1000;
            // proceso
            for (int c = 1; c <= medidor; c++) {// c es el numero de medidores
                double parcial = 0;
                System.out.println("Medidor: " + c);
                for (int r = 1; r <= 10; r++) {// r es el numero de registros
                    System.out.println("Consumo" + r + "(kWh) ");
                    consumo = sc.nextFloat();
                    while (consumo < 1 || consumo > 1000) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (1-1000), intente nuevamente");
                        consumo = sc.nextFloat();
                    }
                    if (consumo == 1000)
                        System.out.println("Cosumo maximo");
                    if (consumo >= 500)
                        estado = "Alto";
                    else
                        estado = "Bajo";
                    switch ((int) consumo / 250) {
                        case 0:
                            nivel = "Bajo";
                            break;
                        case 1:
                            nivel = "Media";
                            break;
                        case 2:
                            nivel = "Alto";
                            break;
                        default:
                            nivel = "Muy alta";
                    }
                    if (consumo >= 500) {
                        if (consumo >= 750)
                            situacion = "Critico";
                        else
                            situacion = "Elevado";

                    } else {
                        if (consumo < 250)
                            situacion = "Eficiente";
                        else
                            situacion = "Normal";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += consumo;
                    mayor = Math.max(mayor, consumo);
                    menor = Math.min(menor, consumo);
                }
                System.out.printf("Parcial medidor %d :  total %.2f | promedio %.2f%n ", c, parcial, parcial / 10);
                suma += parcial;
            }
            float promedio = suma / valido;
            // Datos de salida
            System.out.println("El total procesado " + (valido + rechazado));
            System.out.println("Registros validos " + valido);
            System.out.println("Registros rechazados " + rechazado);
            System.out.printf("El promedio: %.2f%n ", promedio);
            System.out.printf("El mayor valor: %.2f%n ", mayor);
            System.out.printf("El menor valor: %.2f%n ", menor);
            System.out.println("Clasificacion final: "
                    + (promedio < 250 ? "Baja" : promedio < 500 ? "Media" : promedio < 750 ? "Alto" : "Muy alto"));
            System.out.println("Desea repetir ? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}