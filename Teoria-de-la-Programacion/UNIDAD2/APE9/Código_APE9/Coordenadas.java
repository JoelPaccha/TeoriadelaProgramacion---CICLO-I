// Transformar de coordenadas rectangulares a geograficas
// (x;y) -- (vector, rumbo)
// ES, NO, SUR, NOE

import java.util.Scanner;

public class Coordenadas {

    public float transformarTextoNumero(String cadena) {
        String num = "";
        for (int j = 0; j < cadena.length(); j++) {
            if (Character.isDigit(cadena.charAt(j)) || cadena.charAt(j) == '.' || cadena.charAt(j) == '-') {
                num = num + cadena.charAt(j);
            }
        }
        return Float.parseFloat(num);
    }

    public static float calcularVector(float cx, float cy) {
        float vector = (float) Math.sqrt(cx * cx + cy * cy);
        return vector;
    }

    public float calcularRumbo(float cx, float cy) {
        float rumbo = 0.0f;
        if (cx == 0 && cy == 0) {
            rumbo = 0;
        } else if (cy == 0) {
            rumbo = 90;
        } else {
            rumbo = (float) Math.toDegrees(Math.atan(Math.abs(cx) / Math.abs(cy)));
        }
        return rumbo;
    }

    public static String calcularDireccion(float cx, float cy, float rumbo) {
        String direccion = "";
        if (cx == 0 && cy == 0) {
            direccion = "Origen";
        } else if (cx == 0) {
            if (cy > 0) {
                direccion = "N";
            } else {
                direccion = "S";
            }
        } else if (cy == 0) {
            if (cx > 0) {
                direccion = "E";
            } else {
                direccion = "O";
            }
        } else {
            if (cy > 0) {
                direccion = "N ";
            } else {
                direccion = "S ";
            }
            direccion = direccion + String.format("%.2f", rumbo);
            if (cx > 0) {
                direccion = direccion + " E";
            } else {
                direccion = direccion + " O";
            }
        }
        return direccion;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coordenadas coor = new Coordenadas();
        String cadena = "";
        String aux = "";
        float cx = 0.0f;
        float cy = 0.0f;
        float vector = 0.0f;
        float rumbo = 0.0f;
        String direccion = "";

        while (true) {
            System.out.print("Ingrese las coordenadas (x;y) o escriba \"salir\" para terminar su ejecución: ");
            cadena = sc.nextLine();

            if (cadena.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            aux = "";
            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == ';') {
                    cx = coor.transformarTextoNumero(aux);
                    aux = "";
                } else {
                    aux = aux + cadena.charAt(i);
                }
            }
            cy = coor.transformarTextoNumero(aux);

            vector = Coordenadas.calcularVector(cx, cy);
            rumbo = coor.calcularRumbo(cx, cy);
            direccion = Coordenadas.calcularDireccion(cx, cy, rumbo);

            System.out.println("X: " + cx + "   Y: " + cy);
            System.out.println("Vector: " + String.format("%.2f", vector));
            System.out.println("Rumbo: " + String.format("%.2f", rumbo));
            System.out.println("Direccion: " + direccion);
            System.out.println();
        }

        sc.close();
    }
}
