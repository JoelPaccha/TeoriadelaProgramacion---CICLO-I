import  java.util.Scanner;
public class Tabla {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int TABLA = 0;
        int resultado = 0;
        int n = 0;
        System.out.println("Ingrese el número del cual quiere su tabla");
        TABLA = scanner.nextInt();
        System.out.println("Ingrese hasta que número quiere multiplicar");
        n = scanner.nextInt();

        System.out.println("Tabla del " + TABLA + ":");
        for (int i = 1; i <= n; i++) {
            resultado = TABLA * i;
            System.out.println(TABLA + " x " + i + " = " + resultado);
        }
        scanner.close();
    }
}
