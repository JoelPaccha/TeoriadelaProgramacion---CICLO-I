/*NIVEL MEDIO
Ejercicio 253: Sistema de facturación
Una organización necesita desarrollar un sistema para administrar operaciones, pertenecientes a diferentes facturas. El programa debe calcular importes e impuestos y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de facturas que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a importe, expresado en dólares.
El algoritmo debe validar que los datos ingresados se encuentren entre 1 y 10000. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
Para cada registro, determine su clasificación utilizando condiciones simples, dobles y múltiples. Además, incorpore decisiones anidadas que permitan distinguir diferentes situaciones según los valores registrados.
Utilice un ciclo Para para procesar los registros principales, un Mientras para controlar los datos válidos y un Hacer-Mientras para permitir que el usuario repita una operación cuando sea necesario.
Implemente ciclos anidados para procesar los registros agrupados y obtener resultados parciales y generales. Al finalizar, presente un informe que incluya el total procesado, cantidad de registros válidos, cantidad de registros rechazados, promedio, mayor valor, menor valor y clasificación final.
💡 PISTAS TÉCNICAS PARA RESOLVER
•	Analiza qué variables necesitas para almacenar los datos. Considera utilizar contadores para clasificar los registros y acumuladores para calcular los resultados.
•	Antes de programar, identifica las condiciones que determinan cuándo un registro es válido o inválido. Evita mezclar las condiciones de entrada con las de clasificación.
•	Piensa cómo organizarías el procesamiento mediante un ciclo Para. Determina qué información debe actualizarse en cada iteración.
•	Utiliza una estructura Si...Entonces para detectar situaciones particulares y Si...Entonces...Sino para establecer dos posibles resultados.
•	Considera utilizar una estructura Según o En caso de para clasificar los datos en varias categorías.
•	Analiza qué decisiones dependen de otras. Estas situaciones pueden resolverse mediante condicionales anidadas.
•	Determina qué condición permitirá repetir el ingreso de información utilizando Mientras y cuál permitirá ejecutar una operación al menos una vez mediante Hacer...Mientras.
•	Organiza el procesamiento de grupos y registros mediante ciclos anidados. Identifica qué ciclo controla los grupos y cuál procesa sus elementos.
•	Comprueba que los acumuladores comiencen en cero y que los contadores se incrementen únicamente cuando corresponda.
•	Al finalizar, verifica que los resultados parciales coincidan con los resultados generales. */

import java.util.Scanner;

public class Ej_253 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;
        while (O == 1) {
            int facturas = 0;
            float importe = 0.0f;
            float anterior = 0.0f;
            int categoria = 0;
            float total = 0.0f;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            float mayor = 1.0f;
            float menor = 10001.0f;
            int pequenos = 0;
            int medianos = 0;
            int grandes = 0;
            int muyGrandes = 0;
            float totalFactura = 0.0f;
            float mayorFactura = 1.0f;
            float menorFactura = 10001.0f;
            float iva = 0.0f;
            float ivaFactura = 0.0f;
            float ivaTotal = 0.0f;
            float promedio = 0.0f;
            float promedioFactura = 0.0f;
            System.out.println("Ingrese el número de facturas");
            facturas = sc.nextInt();
            while (facturas <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                facturas = sc.nextInt();
            }
            for (int f = 1; f <= facturas; f++) {
                totalFactura = 0;
                mayorFactura = 1;
                menorFactura = 10001;
                ivaFactura = 0;
                anterior = 0;
                System.out.println("Factura " + f);
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (dólares)");
                    importe = sc.nextFloat();
                    while (importe < 1 || importe > 10000) {
                        System.out.println("Dato inválido, debe estar entre 1 y 10000");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        importe = sc.nextFloat();
                    }
                    validos++;
                    if (importe == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }
                    if (importe <= 2500) {
                        categoria = 1;
                    } else if (importe <= 5000) {
                        categoria = 2;
                    } else if (importe <= 7500) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }
                    switch (categoria) {
                        case 1:
                            System.out.println("Importe: Pequeño");
                            pequenos++;
                            break;
                        case 2:
                            System.out.println("Importe: Mediano");
                            medianos++;
                            break;
                        case 3:
                            System.out.println("Importe: Grande");
                            grandes++;
                            break;
                        case 4:
                            muyGrandes++;
                            if (importe > 9000) {
                                System.out.println("Importe: Muy grande - REQUIERE AUTORIZACIÓN");
                            } else {
                                System.out.println("Importe: Muy grande");
                            }
                            break;
                    }
                    if (importe >= 5000) {
                        System.out.println("Importe alto");
                    } else {
                        System.out.println("Importe bajo");
                    }
                    iva = importe * 0.15f;
                    System.out.println("IVA 15%: " + iva + " dólares");
                    ivaFactura = ivaFactura + iva;
                    ivaTotal = ivaTotal + iva;
                    totalFactura = totalFactura + importe;
                    total = total + importe;
                    if (importe > mayorFactura) {
                        mayorFactura = importe;
                    }
                    if (importe < menorFactura) {
                        menorFactura = importe;
                    }
                    if (importe > mayor) {
                        mayor = importe;
                    }
                    if (importe < menor) {
                        menor = importe;
                    }
                    anterior = importe;
                }
                promedioFactura = totalFactura / 5;
                System.out.println("Resultados de la factura " + f);
                System.out.println("Total: " + totalFactura + " dólares");
                System.out.println("Promedio: " + promedioFactura + " dólares");
                System.out.println("Mayor: " + mayorFactura + " dólares");
                System.out.println("Menor: " + menorFactura + " dólares");
                System.out.println("IVA de la factura: " + ivaFactura + " dólares");
                System.out.println("Total con IVA: " + (totalFactura + ivaFactura) + " dólares");
            }
            promedio = total / validos;
            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " dólares");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " dólares");
            System.out.println("Mayor valor: " + mayor + " dólares");
            System.out.println("Menor valor: " + menor + " dólares");
            System.out.println("IVA total: " + ivaTotal + " dólares");
            System.out.println("Total general con IVA: " + (total + ivaTotal) + " dólares");
            System.out.println("Pequeños: " + pequenos);
            System.out.println("Medianos: " + medianos);
            System.out.println("Grandes: " + grandes);
            System.out.println("Muy grandes: " + muyGrandes);
            if (promedio <= 2500) {
                System.out.println("Clasificación final: Pequeño");
            } else if (promedio <= 5000) {
                System.out.println("Clasificación final: Mediano");
            } else if (promedio <= 7500) {
                System.out.println("Clasificación final: Grande");
            } else {
                System.out.println("Clasificación final: Muy grande");
            }
            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }
        sc.close();
    }
}