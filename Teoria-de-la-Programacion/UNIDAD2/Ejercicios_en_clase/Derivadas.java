import java.util.Scanner;

public class Derivadas {

    static boolean esNumero(String s) {
        if (s.length() == 0) return false;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    static boolean esTermino(String t) {
        int p = t.indexOf('x');
        if (p == -1) return esNumero(t);
        return (p == 0 || esNumero(t.substring(0, p))) && esNumero(t.substring(p + 1));
    }

    static int coef(String t) {
        int p = t.indexOf('x');
        if (p == -1) return Integer.parseInt(t);
        if (p == 0) return 1;
        return Integer.parseInt(t.substring(0, p));
    }

    static int exp(String t) {
        int p = t.indexOf('x');
        if (p == -1) return 0;
        return Integer.parseInt(t.substring(p + 1));
    }

    static String termino(int c, int n) {
        if (c == 0) return "0";
        if (n == 0) return "" + c;
        return c + "x" + n;
    }

    static String derivar(String t) {
        return termino(coef(t) * exp(t), exp(t) - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String e, a = "", b = "", r;
        int op, p, c1 = 0, c2 = 0;
        boolean ok;
        do {
            System.out.print("Ingrese el ejercicio (fin para salir): ");
            e = sc.nextLine();
            if (!e.equals("fin")) {
                System.out.println("1.Constante 2.Potencia 3.Constante por funcion 4.Suma 5.Resta 6.Producto 7.Cociente");
                op = sc.nextInt();
                sc.nextLine();
                r = "";
                ok = false;
                if (op >= 4 && op <= 7) {
                    p = e.indexOf("+-*/".charAt(op - 4));
                    ok = p > 0 && esTermino(e.substring(0, p)) && esTermino(e.substring(p + 1));
                    if (ok) {
                        a = e.substring(0, p);
                        b = e.substring(p + 1);
                        c1 = coef(a) * exp(a) * coef(b);
                        c2 = coef(a) * coef(b) * exp(b);
                    }
                }
                switch (op) {
                    case 1:
                        if (esNumero(e)) r = "0";
                        break;
                    case 2:
                        if (e.length() > 1 && e.charAt(0) == 'x' && esNumero(e.substring(1))) r = derivar(e);
                        break;
                    case 3:
                        p = e.indexOf('x');
                        if (p > 0 && esNumero(e.substring(0, p)) && esNumero(e.substring(p + 1))) r = derivar(e);
                        break;
                    case 4:
                        if (ok) r = derivar(a) + "+" + derivar(b);
                        break;
                    case 5:
                        if (ok) r = derivar(a) + "-" + derivar(b);
                        break;
                    case 6:
                        if (ok) r = termino(c1 + c2, exp(a) + exp(b) - 1);
                        break;
                    case 7:
                        if (ok) r = "(" + termino(c1 - c2, exp(a) + exp(b) - 1) + ")/(" + termino(coef(b) * coef(b), exp(b) * 2) + ")";
                        break;
                }
                if (r.equals("")) System.out.println("El ejercicio no se puede resolver con esta regla porque no cumple el formato");
                else System.out.println("Resultado: " + r);
            }
        } while (!e.equals("fin"));
    }
}