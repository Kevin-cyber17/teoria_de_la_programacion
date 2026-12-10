import java.util.Scanner;

public class Ejercicio_084 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int paciente; // la cantidad de pacientes
        int prioridad; // nivel de prioridad (1-100)
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do {
                System.out.println("La cantidad de pacientes: ");
                paciente = sc.nextInt();
            } while (paciente <= 0);
            int valido = 0, rechazado = 0;
            int suma = 0, mayor = 1, menor = 100;
            // proceso
            for (int c = 1; c <= paciente; c++) {// c es el numero de paciente
                int parcial = 0;
                System.out.println("Pacientes: " + c + " --- ");
                for (int r = 1; r <= 10; r++) {// r es el numero de registros
                    System.out.println("Prioridad" + r + "(puntos) ");
                    prioridad = sc.nextInt();
                    while (prioridad < 1 || prioridad > 100) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (1-100), intente nuevamente");
                        prioridad = sc.nextInt();
                    }
                    if (prioridad == 100)
                        System.out.println("Prioridad maximo");
                    if (prioridad >= 50)
                        estado = "Urgente";
                    else
                        estado = "No urgente";
                    switch (prioridad / 25) {
                        case 0:
                            nivel = "Baja";
                            break;
                        case 1:
                            nivel = "Media";
                            break;
                        case 2:
                            nivel = "Alto";
                            break;
                        default:
                            nivel = "Muy alto";
                    }
                    if (prioridad >= 50) {
                        if (prioridad >= 75)
                            situacion = "Critico";
                        else
                            situacion = "Grave";

                    } else {
                        if (prioridad < 25)
                            situacion = "Leve";
                        else
                            situacion = "Moderado";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += prioridad;
                    mayor = Math.max(mayor, prioridad);
                    menor = Math.min(menor, prioridad);
                }
                System.out.printf("Parcial paciente %d :  total %d | promedio %.2f%n ", c, parcial, parcial / 10.0);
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
                    + (promedio < 25 ? "Baja" : promedio < 50 ? "Media" : promedio < 75 ? "Alta" : "Muy alta"));
            System.out.println("Desea repetir ? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}