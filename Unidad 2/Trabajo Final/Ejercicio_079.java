import java.util.Scanner;

public class Ejercicio_079 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;
        // Datos de entrada
        do {
            int cliente;
            do {
                System.out.println("Cantidad de clientes: ");
                cliente = sc.nextInt();
            } while (cliente <= 0);
            int Cant_valido = 0, Cant_rechazada = 0;
            float suma = 0, mayor = 0, menor = 10000;
            // Proceso
            for (int c = 1; c <= cliente; c++) { // c es el numero de cliente de clientes
                float parcial = 0;
                System.out.println(" Numero de clientes " + c + "---");
                for (int r = 1; r <= 10; r++) { // r = numero de registros
                    System.out.println("Saldo " + r + " $$: ");
                    float saldo = sc.nextFloat();
                    while (saldo < 0 || saldo > 10000) {
                        Cant_rechazada++;
                        System.out.println("Invalido el saldo debe ser desde (0-10000) ");
                        saldo = sc.nextFloat();
                    }
                    if (saldo == 0)
                        System.out.println("Cuenta sin Fondos ");
                    String estado;
                    if (saldo >= 1000)
                        estado = "Estable";
                    else
                        estado = "Bajo";
                    String nivel;
                    switch ((int) (saldo / 1000)) {
                        case 0:
                            nivel = "Bajo";
                            break;
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            nivel = "Medio";
                            break;
                        case 5:
                        case 6:
                        case 7:
                            nivel = "Alto";
                            break;
                        default:
                            nivel = "Premium";
                    }
                    String alerta;
                    if (saldo >= 5000) {
                        if (saldo >= 9000)
                            alerta = "Alerta";
                        else
                            alerta = "Preferente";
                    } else {
                        if (saldo < 500)
                            alerta = "Bajo minimo";
                        else
                            alerta = "Normal";
                    }
                    System.out.println("  -> " + nivel + " | " + estado + " | " + alerta);
                    Cant_valido++;
                    parcial += saldo;
                    mayor = Math.max(mayor, saldo);
                    menor = Math.min(menor, saldo);
                }
                System.out.printf("Parcial cliente %d:  total %.2f | promedio %.2f%n", c, parcial, parcial / 10);
                suma += parcial;
            }
            double promedio = suma / Cant_valido;
            System.out.println("Total procesado " + (Cant_valido + Cant_rechazada));
            System.out.println("Registro validos " + Cant_valido);
            System.out.println("Registros rechazados " + Cant_rechazada);
            System.out.printf("Promedio: %.2f%nMayor valor: %.2f%nMenor valor: %.2f%n", promedio, mayor, menor);
            System.out.println("Clasificacion final : "
                    + (promedio < 1000 ? "Bajo" : promedio < 5000 ? "Medio" : promedio < 8000 ? "Alto" : "Premium"));
            System.out.print("Desea repetir el codigo ? (S/N):");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}