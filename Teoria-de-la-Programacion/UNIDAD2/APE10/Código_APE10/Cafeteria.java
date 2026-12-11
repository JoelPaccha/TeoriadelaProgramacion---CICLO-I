import java.util.Scanner;

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int clientes, producto, cantidad;
        float precio = 0.0f;
        float pago = 0.0f;
        float total = 0.0f;
        String nombre;
        do {
            System.out.print("Ingrese la cantidad de clientes: ");
            clientes = sc.nextInt();
            if (clientes <= 0) System.out.println("Error: debe haber al menos 1 cliente, intente de nuevo.");
        } while (clientes <= 0);
        for (int i = 1; i <= clientes; i++) {
            sc.nextLine();
            System.out.print("\nNombre del cliente " + i + ": ");
            nombre = sc.nextLine();
            do {
                System.out.print("Producto (1 = Cafe, 2 = Sandwich, 3 = Jugo natural): ");
                producto = sc.nextInt();
                switch (producto) {
                    case 1: precio = 1.50f; break;
                    case 2: precio = 2.50f; break;
                    case 3: precio = 2.00f; break;
                    default:
                        precio = 0;
                        System.out.println("Error: producto invalido, intente de nuevo.");
                }
            } while (precio == 0);
            do {
                System.out.print("Cantidad: ");
                cantidad = sc.nextInt();
                if (cantidad <= 0) System.out.println("Error: la cantidad debe ser mayor que 0, intente de nuevo.");
            } while (cantidad <= 0);
            pago = precio * cantidad;
            total += pago;
            System.out.printf("%s debe pagar: $%.2f%n", nombre, pago);
        }
        System.out.printf("%nTotal recaudado: $%.2f%n", total);
    }
}