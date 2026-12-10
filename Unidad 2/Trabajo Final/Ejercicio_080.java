import java.util.Scanner;

public class Ejercicio_080 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int operario; // cantidad de operarios
        float p; //
        char repetir;
        do {
            do {
                System.out.println("Cantidad de resgistros operarios");
                operario = sc.nextInt();
            } while (operario <= 0);
            int Registro_val = 0, Registro_recha = 0;
            float suma = 0, mayor = 10, menor = 2000;
            for (int a = 1; a <= operario; a++) { // numero de operario
                float parcial = 0;
                System.out.println("Operario " + a + " --- ");
                for (int r = 1; r <= 10; r++) { // numero de registro
                    System.out.println("Producion " + r + "(unidades): ");
                    p = sc.nextFloat(); // produccion de registros en unidades
                    while (p < 10 || p > 2000) {
                        Registro_recha++;
                        System.out.println("Los datos son invalidos (10-2000), intente de nuevo ");
                        p = sc.nextFloat();
                    }
                    if (p == 2000)
                        System.out.println(" Produccion maxima ");
                    String estado;
                    if (p >= 1000)
                        estado = "Cumple";
                    else
                        estado = "No cumple";
                    String nivel;
                    switch ((int) (p / 500)) {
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
                    String situacion;
                    if (p >= 1000) {
                        if (p >= 1500)
                            situacion = "Excelente";
                        else
                            situacion = "Bueno";
                    } else {
                        if (p < 500)
                            situacion = "Critico";
                        else
                            situacion = "Regular";
                    }
                    System.out.println(" -> " + nivel + " | " + estado + " | " + situacion);
                    Registro_val++;
                    parcial += p;
                    mayor = Math.max(mayor, p);
                    menor = Math.min(menor, p);
                }
                System.out.printf("Parcial operario %d : total %.2f | promedio %.2f%n", a, parcial, parcial / 10);
                suma += parcial;
            }
            float promedio = suma / Registro_val;
            System.out.println("El total procesado " + (Registro_val + Registro_recha));
            System.out.println("Registros validos " + Registro_val);
            System.out.println("Registros rechazados" + Registro_recha);
            System.out.printf("El promedio es: %.2f%n ", promedio);
            System.out.printf("El mayor valor: %.2f%n ", mayor);
            System.out.printf("El menor valor : %.2f%n ", menor);
            System.out.println("Clasificacion final : " +
                    (promedio < 500 ? "Baja" : promedio < 1000 ? "Media" : promedio < 1500 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir? (S/N)");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}