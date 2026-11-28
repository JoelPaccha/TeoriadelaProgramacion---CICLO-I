/*Un sistema solicita al usuario ingresar su contraseña, tiene un máximo de 3 intentos.
Si la contraseña es correcta mostrar "Acceso concedido", caso contrario mostrar los intentos
restantes y si se agotan mostrar "Cuenta bloqueada" */

import java.util.Scanner;

public class contrasenas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String clave = "1234";
        String c;
        int i;
        int ok = 0;

        System.out.println("INICIO DE SESION");

        for (i = 1; i <= 3; i++) {
            System.out.print("Ingrese la contraseña: ");
            c = sc.next();

            if (c.equals(clave)) {
                ok = 1;
                break;
            } else {
                if (i < 3) {
                    System.out.println("Contraseña incorrecta, le quedan " + (3 - i) + " intentos");
                }
            }
        }

        if (ok == 1) {
            System.out.println("Acceso concedido");
        } else {
            System.out.println("Cuenta bloqueada");
        }
    }
}
