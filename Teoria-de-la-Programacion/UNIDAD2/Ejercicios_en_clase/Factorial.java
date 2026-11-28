import  java.util.Scanner;
public class Factorial {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        long factorial = 1;
        System.out.println("Ingrese el número del cual quiere su factorial");
        numero = scanner.nextInt();

            for (int i = 1; i <= numero; i++) {
                factorial = factorial * i;
            }
            System.out.println("El factorial de " + numero + " es: " + factorial);
        
        scanner.close();
    }
}

//int normal, long grande, y short 4 digitos, para enteros grandes usar long.big integer no

// while, primero se hace, luego pregunta. do while, primero se pregunta, luego se ejecuta.