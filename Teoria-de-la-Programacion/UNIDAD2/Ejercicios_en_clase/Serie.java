import java.util.Scanner;

public class Serie {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("¿Cuántos términos de la serie desea calcular? ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Ingrese un número mayor que 0.");
            }
        } while (n <= 0);

        double suma = 0;
        double factorial = 1;
        int numero = 1;
        long fib1 = 0;
        long fib2 = 1;

        String lineaOperaciones = "S = ";
        String lineaResultados = "    ";

        for (int i = 1; i <= n; i++) {
            double termino = factorial / fib2;
            String signo = "+";

            if (i % 2 == 0) {
                termino = -termino;
                signo = "-";
            }

            suma = suma + termino;

            String operacion = numero + "!/" + fib2;
            String resultado = String.format("%.2f", termino);
            if (i > 1) {
                operacion = signo + " " + operacion;
            }

            int ancho = Math.max(operacion.length(), resultado.length()) + 3;
            lineaOperaciones = lineaOperaciones + String.format("%-" + ancho + "s", operacion);
            lineaResultados = lineaResultados + String.format("%-" + ancho + "s", resultado);

            numero = numero + 2;
            factorial = factorial * (numero - 1) * numero;

            long siguiente = fib1 + fib2;
            fib1 = fib2;
            fib2 = siguiente;
        }

        System.out.println(lineaOperaciones);
        System.out.println(lineaResultados);
        System.out.printf("%nResultado final S = %.2f%n", suma);
        sc.close();
    }
}
