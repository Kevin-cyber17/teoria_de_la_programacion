import java.util.Scanner;

public class Ejercicio_082 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos de entrada
        int lector;
        int libros;
        char repetir;
        String estado;
        String nivel;
        String situacion;
        do {
            do {
                System.out.println("La cantidad de lectores: ");
                lector = sc.nextInt();
            } while (lector <= 0);
            int valido = 0, rechazado = 0;
            float suma = 0, mayor = 0, menor = 30;
            // Proceso
            for (int c = 1; c <= lector; c++) { // c es el numero de lectores
                double parcial = 0;
                System.out.println("Lector" + c);
                for (int r = 1; r <= 10; r++) { // r es el numero de registro
                    System.out.println("Libros prestados" + r);
                    libros = sc.nextInt();
                    while (libros < 0 || libros > 30) {
                        rechazado++;
                        System.out.println("Los datos son invalidos (0-30) , intente nuevamente");
                        libros = sc.nextInt();
                    } // Clasificacion en nivel, estado y situacion;
                    if (libros == 0)
                        System.out.println("Sin prestamos");
                    if (libros >= 16)
                        estado = "Frecuente";
                    else
                        estado = "Ocacional";
                    switch (libros / 8) {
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
                            nivel = "muy alta";
                            break;
                    }
                    if (libros >= 16) {
                        if (libros >= 24)
                            situacion = "Muy activo";
                        else
                            situacion = "Activo";
                    } else {
                        if (libros < 8)
                            situacion = "Poco activo";
                        else
                            situacion = "Regular";
                    }
                    System.out.println("->" + nivel + " | " + estado + " | " + situacion);
                    valido++;
                    parcial += libros;
                    mayor = Math.max(mayor, libros);
                    menor = Math.min(menor, libros);
                }
                System.out.printf("Parcial lector %d : total %.2f | promedio %.2f%n", c, parcial, parcial / 10);
                suma += parcial;
            }
            float promedio = suma / valido;
            // Datos de salida
            System.out.println("El total procesado " + (valido + rechazado));
            System.out.println("Registros validos " + valido);
            System.out.println("Registros rechazados " + rechazado);
            System.out.printf("El promedio: %.2f%n", promedio);
            System.out.printf("El mayor valor: %.2f%n", mayor);
            System.out.printf("El menor valor: %.2f%n", menor);
            System.out.println("Clasificacion final: "
                    + (promedio < 8 ? "Baja " : promedio < 16 ? "Media " : promedio < 24 ? "Alta " : "Muy alta "));
            System.out.println("Desea repetir? (S/N) ");
            repetir = Character.toUpperCase(sc.next().charAt(0));
        } while (repetir == 'S');
        sc.close();
    }
}