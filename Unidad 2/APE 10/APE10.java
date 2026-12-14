import java.util.Scanner;

public class APE10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad_clientes = 0, productos = 0;
        String cliente = "";
        float valor = 0, valor_total = 0, precio = 0;
        int opcion = 0;
        System.out.println("Ingrese la cantidad de clientes");
        cantidad_clientes = sc.nextInt();
        for (int i = 1; i <= cantidad_clientes; i++) {
            System.out.println("Cliente " + i + " ");
            System.out.println("Ingrese el nombre del cliente ");
            cliente = sc.next();
            do {
                System.out.println("Seleccione el producto 1.Cafe 2.Sandwich 3. Jugo Natural ");
                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 3)
                    System.out.println("Opcion invalida , intente de nuevo ");
            } while (opcion < 1 || opcion > 3);
            {
                System.out.println("Ingrese la cantidad de productos ");
                productos = sc.nextInt();
                switch (opcion) {
                    case 1:
                        precio = 1.50f;
                        break;
                    case 2:
                        precio = 2.50f;
                        break;
                    case 3:
                        precio = 2.00f;
                        break;
                }
                valor = precio * productos;
                System.out.printf("Cliente %s  | Valor a pagar : $%.2f\n ", cliente, valor);
                valor_total += valor;
            }
        }
        System.out.println("El total recaudado de ventas : " + valor_total);
        sc.close();
    }
}