import  java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sn = new Scanner (System.in) ;
        int dividendo, divisor, cont = 0 ;
        System.out.println("Ingrese el dividendo");
        dividendo = sn.nextInt() ;
        System.out.println("Ingrese el divisor");
        divisor = sn.nextInt() ;
        while (dividendo >= divisor && divisor > 0) {
            dividendo = dividendo - divisor ;
            cont++;
        }
        if (cont > 0) {
           System.out.println("El resultado es " + cont+ " y el residuo es " + dividendo);
        }
        System.out.println("No se puede dividir para 0");
    }
} 

// UN SOLO ANDERSON EVALUA TODA LA CONDICION, 2 ANDERSON EVALUA UNO POR UNO, SINO SE CUMPLE UNO, NO EVALUA EL OTRO