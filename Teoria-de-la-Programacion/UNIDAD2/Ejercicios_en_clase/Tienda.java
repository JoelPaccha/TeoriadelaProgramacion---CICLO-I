/*Una pequeña tienda desea procesar las ventas realizadas durante el día, para ello se debe desarrollar lo siguiente: Para cada venta se debe
solicitar: código de la venta, nombre del cliente, el nombre del producto vendido, cantidad unitaria, precio  unitario, precio total, cabe señalar
que pueden ser varios productos, el ingreso de las ventas finalizará cuando se introduzca la palabra "FIN", el sistema calculará el total de la venta,
el total de las ventas del dia, cuántas ventas se procesarón, y cuatro mostrar todas las ventas al finalizar el programa.*/

import java.util.Locale;
import java.util.Scanner;

public class Tienda {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        String codigo;
        String cliente;
        String producto;
        String respuesta;
        int cantidad;
        double precioUnitario;
        double precioTotal;
        double totalVenta;
        double totalDia = 0.0;
        int numeroVentas = 0;
        String reporte = "";   

        System.out.println("Registro de ventas en el día");
        System.out.print("Ingrese el código de la venta o 'FIN' si desea terminar: ");
        codigo = sc.nextLine().trim();

        
        while (!codigo.equalsIgnoreCase("FIN")) {
            System.out.print("Nombre del cliente: ");
            cliente = sc.nextLine();

            totalVenta = 0.0;
            int numeroProductos = 0;
            String detalle = "";

            do {
                numeroProductos++;
                System.out.println("Producto " + numeroProductos);
                System.out.print("Nombre del producto: ");
                producto = sc.nextLine();

                do {
                    System.out.print("Cantidad: ");
                    cantidad = sc.nextInt();
                    if (cantidad <= 0) {
                        System.out.println("Cantidad inválida, debe ser mayor a 0.");
                    }
                } while (cantidad <= 0);

                do {
                    System.out.print("Precio unitario: ");
                    precioUnitario = sc.nextDouble();
                    if (precioUnitario <= 0) {
                        System.out.println("Precio inválido, debe ser mayor a 0.");
                    }
                } while (precioUnitario <= 0);
                sc.nextLine(); 

                precioTotal = cantidad * precioUnitario;
                precioTotal = Math.round(precioTotal * 100) / 100.0;
                System.out.println("Precio total: " + precioTotal);

                totalVenta += precioTotal;
                detalle += "     " + producto + " | Cant: " + cantidad + " | P.Unit: " + precioUnitario
                        + " | P.Total: " + precioTotal + "\n";

                System.out.print("¿Agregar otro producto? (S/N): ");
                respuesta = sc.nextLine().trim();
            } while (respuesta.equalsIgnoreCase("S"));

            totalVenta = Math.round(totalVenta * 100) / 100.0;
            System.out.println("TOTAL DE LA VENTA: " + totalVenta);
            System.out.println();

            numeroVentas++;
            totalDia += totalVenta;

            reporte += "Venta #" + numeroVentas + " - Código: " + codigo + " - Cliente: " + cliente + "\n"
                    + detalle
                    + "Total de la venta: " + totalVenta + "\n\n";

            System.out.print("Ingrese el código de la venta o 'FIN' si desea terminar: ");
            codigo = sc.nextLine().trim();
        }

        totalDia = Math.round(totalDia * 100) / 100.0;

        System.out.println();
        System.out.println("Resumen de ventas del día: ");
        if (numeroVentas == 0) {
            System.out.println("No se registraron ventas.");
        } else {
            System.out.print(reporte);
        }
        System.out.println("Ventas procesadas: " + numeroVentas);
        System.out.println("Total de ventas del día: " + totalDia);

        sc.close();
    }

}
