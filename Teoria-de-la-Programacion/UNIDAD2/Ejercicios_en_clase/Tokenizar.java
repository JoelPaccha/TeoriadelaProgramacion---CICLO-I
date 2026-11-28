import java.util.Scanner;
import java.util.StringTokenizer;

public class Tokenizar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una cadena separada por comas: ");
        String cadena = sc.nextLine();

        StringTokenizer tokens = new StringTokenizer(cadena, ",");

        int i = 1;
        while (tokens.hasMoreTokens()) {
            String parte = tokens.nextToken().trim();
            System.out.println(parte);
            i++; 
        }

        sc.close();
    }
}
