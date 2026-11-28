/*Una persona realiza compras y debe ingresar el precio de cada producto, pide calcular cuantos productos compro y el total, si compra mas de 100 dolares 
aplicar el 5 % de descuento */

import java.util.Locale;
import java.util.Scanner;

public class productos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        double precio = 0.0;
        double total = 0.0;
        int contador = 0;
        System.out.println(" REGISTRO DE COMPRAS ");
        System.out.println("Ingrese el precio de cada producto, si no requiere ingresar más use 0");

        System.out.print("Precio del producto 1: ");
        precio = sc.nextDouble();

        while (precio != 0) {
            if (precio < 0) {
                System.out.println("Precio inválido, no puede ser negativo.");
            } else {
                contador++;
                total += precio;
            }
            System.out.print("Precio del producto " + (contador + 1) + ": ");
            precio = sc.nextDouble();
        }

        double descuento = 0;
        if (total > 100) {
            descuento = total * 0.05;
        }
        double totalPagar = total - descuento;

        total = Math.round(total * 100) / 100.0;
        descuento = Math.round(descuento * 100) / 100.0;
        totalPagar = Math.round(totalPagar * 100) / 100.0;

        System.out.println();
        System.out.println("RESUMEN DE LA COMPRA");
        System.out.println("Cantidad de productos: " + contador);
        System.out.println("Subtotal: " + total);
        if (descuento > 0) {
            System.out.println("Descuento 5%: " + descuento);
        } else {
            System.out.println("No tiene descuento");
        }
        System.out.println("Total a pagar: " + totalPagar);

        sc.close();
    }
}
