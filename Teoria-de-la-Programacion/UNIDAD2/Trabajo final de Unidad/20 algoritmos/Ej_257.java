/*NIVEL MEDIO
Ejercicio 257: Control de ventas comerciales
Una organización necesita desarrollar un sistema para administrar ventas, pertenecientes a diferentes vendedores. El programa debe analizar el rendimiento comercial y realizar la siguiente actividad: evaluación de metas.
El sistema deberá solicitar la cantidad de vendedores que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a total vendido, expresado en dólares.
El algoritmo debe validar que los datos ingresados se encuentren entre 100 y 5000. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_257 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;

        while (O == 1) {
            int vendedores = 0;
            float venta = 0.0f;
            int categoria = 0;
            float total = 0.0f;
            int validos = 0;
            int rechazados = 0;
            int metas = 0;
            int noMetas = 0;
            float mayor = 100.0f;
            float menor = 5001.0f;
            int bajas = 0;
            int regulares = 0;
            int buenas = 0;
            int excelentes = 0;
            float totalVendedor = 0.0f;
            float mayorVendedor = 100.0f;
            float menorVendedor = 5001.0f;
            int metasVendedor = 0;
            float promedio = 0.0f;
            float promedioVendedor = 0.0f;
            float cumplimiento = 0.0f;

            System.out.println("Ingrese el número de vendedores");
            vendedores = sc.nextInt();
            while (vendedores <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                vendedores = sc.nextInt();
            }

            for (int v = 1; v <= vendedores; v++) {
                totalVendedor = 0;
                mayorVendedor = 100;
                menorVendedor = 5001;
                metasVendedor = 0;
                System.out.println("Vendedor " + v);

                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (dólares)");
                    venta = sc.nextFloat();
                    while (venta < 100 || venta > 5000) {
                        System.out.println("Dato inválido, debe estar entre 100 y 5000");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        venta = sc.nextFloat();
                    }
                    validos++;

                    if (venta < 500) {
                        System.out.println("Alerta: venta muy baja");
                    }

                    if (venta <= 1000) {
                        categoria = 1;
                    } else if (venta <= 2500) {
                        categoria = 2;
                    } else if (venta <= 4000) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Venta: Baja");
                            bajas++;
                            break;
                        case 2:
                            System.out.println("Venta: Regular");
                            regulares++;
                            break;
                        case 3:
                            System.out.println("Venta: Buena");
                            buenas++;
                            break;
                        case 4:
                            excelentes++;
                            if (venta > 4500) {
                                System.out.println("Venta: Excelente - VENDEDOR ESTRELLA");
                            } else {
                                System.out.println("Venta: Excelente");
                            }
                            break;
                    }

                    if (venta >= 2500) {
                        System.out.println("Meta alcanzada");
                        metas++;
                        metasVendedor++;
                    } else {
                        System.out.println("Meta no alcanzada");
                        noMetas++;
                    }

                    totalVendedor = totalVendedor + venta;
                    total = total + venta;

                    if (venta > mayorVendedor) {
                        mayorVendedor = venta;
                    }
                    if (venta < menorVendedor) {
                        menorVendedor = venta;
                    }
                    if (venta > mayor) {
                        mayor = venta;
                    }
                    if (venta < menor) {
                        menor = venta;
                    }
                }

                promedioVendedor = totalVendedor / 5;
                System.out.println("Resultados del vendedor " + v);
                System.out.println("Total: " + totalVendedor + " dólares");
                System.out.println("Promedio: " + promedioVendedor + " dólares");
                System.out.println("Mayor: " + mayorVendedor + " dólares");
                System.out.println("Menor: " + menorVendedor + " dólares");
                System.out.println("Metas alcanzadas: " + metasVendedor + " de 5");
            }

            promedio = total / validos;
            cumplimiento = metas * 100f / validos;

            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " dólares");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " dólares");
            System.out.println("Mayor valor: " + mayor + " dólares");
            System.out.println("Menor valor: " + menor + " dólares");
            System.out.println("Metas alcanzadas: " + metas);
            System.out.println("Metas no alcanzadas: " + noMetas);
            System.out.println("Cumplimiento de metas: " + cumplimiento + " %");
            System.out.println("Bajas: " + bajas);
            System.out.println("Regulares: " + regulares);
            System.out.println("Buenas: " + buenas);
            System.out.println("Excelentes: " + excelentes);

            if (promedio <= 1000) {
                System.out.println("Clasificación final: Baja");
            } else if (promedio <= 2500) {
                System.out.println("Clasificación final: Regular");
            } else if (promedio <= 4000) {
                System.out.println("Clasificación final: Buena");
            } else {
                System.out.println("Clasificación final: Excelente");
            }

            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }

        sc.close();
    }
}