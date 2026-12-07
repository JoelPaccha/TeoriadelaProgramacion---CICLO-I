/*NIVEL MEDIO
Ejercicio 256: Sistema de calificaciones académicas
Una organización necesita desarrollar un sistema para administrar calificaciones, pertenecientes a diferentes estudiantes. El programa debe evaluar el rendimiento académico y realizar la siguiente actividad: evaluación de metas.
El sistema deberá solicitar la cantidad de estudiantes que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a promedio, expresado en puntos.
El algoritmo debe validar que los datos ingresados se encuentren entre 0 y 100. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_256 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;

        while (O == 1) {
            int estudiantes = 0;
            float calificacion = 0.0f;
            int categoria = 0;
            float total = 0.0f;
            int validos = 0;
            int rechazados = 0;
            int metas = 0;
            int noMetas = 0;
            float mayor = 0.0f;
            float menor = 101.0f;
            int insuficientes = 0;
            int regulares = 0;
            int buenos = 0;
            int excelentes = 0;
            float totalEstudiante = 0.0f;
            float mayorEstudiante = 0.0f;
            float menorEstudiante = 101.0f;
            int metasEstudiante = 0;
            float promedio = 0.0f;
            float promedioEstudiante = 0.0f;
            float cumplimiento = 0.0f;

            System.out.println("Ingrese el número de estudiantes");
            estudiantes = sc.nextInt();
            while (estudiantes <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                estudiantes = sc.nextInt();
            }

            for (int e = 1; e <= estudiantes; e++) {
                totalEstudiante = 0;
                mayorEstudiante = 0;
                menorEstudiante = 101;
                metasEstudiante = 0;
                System.out.println("Estudiante " + e);

                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (puntos)");
                    calificacion = sc.nextFloat();
                    while (calificacion < 0 || calificacion > 100) {
                        System.out.println("Dato inválido, debe estar entre 0 y 100");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        calificacion = sc.nextFloat();
                    }
                    validos++;

                    if (calificacion < 40) {
                        System.out.println("Alerta: rendimiento crítico");
                    }

                    if (calificacion <= 50) {
                        categoria = 1;
                    } else if (calificacion <= 70) {
                        categoria = 2;
                    } else if (calificacion <= 85) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Rendimiento: Insuficiente");
                            insuficientes++;
                            break;
                        case 2:
                            System.out.println("Rendimiento: Regular");
                            regulares++;
                            break;
                        case 3:
                            System.out.println("Rendimiento: Bueno");
                            buenos++;
                            break;
                        case 4:
                            excelentes++;
                            if (calificacion > 95) {
                                System.out.println("Rendimiento: Excelente - SOBRESALIENTE");
                            } else {
                                System.out.println("Rendimiento: Excelente");
                            }
                            break;
                    }

                    if (calificacion >= 70) {
                        System.out.println("Meta alcanzada");
                        metas++;
                        metasEstudiante++;
                    } else {
                        System.out.println("Meta no alcanzada");
                        noMetas++;
                    }

                    totalEstudiante = totalEstudiante + calificacion;
                    total = total + calificacion;

                    if (calificacion > mayorEstudiante) {
                        mayorEstudiante = calificacion;
                    }
                    if (calificacion < menorEstudiante) {
                        menorEstudiante = calificacion;
                    }
                    if (calificacion > mayor) {
                        mayor = calificacion;
                    }
                    if (calificacion < menor) {
                        menor = calificacion;
                    }
                }

                promedioEstudiante = totalEstudiante / 5;
                System.out.println("Resultados del estudiante " + e);
                System.out.println("Total: " + totalEstudiante + " puntos");
                System.out.println("Promedio: " + promedioEstudiante + " puntos");
                System.out.println("Mayor: " + mayorEstudiante + " puntos");
                System.out.println("Menor: " + menorEstudiante + " puntos");
                System.out.println("Metas alcanzadas: " + metasEstudiante + " de 5");
            }

            promedio = total / validos;
            cumplimiento = metas * 100f / validos;

            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " puntos");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " puntos");
            System.out.println("Mayor valor: " + mayor + " puntos");
            System.out.println("Menor valor: " + menor + " puntos");
            System.out.println("Metas alcanzadas: " + metas);
            System.out.println("Metas no alcanzadas: " + noMetas);
            System.out.println("Cumplimiento de metas: " + cumplimiento + " %");
            System.out.println("Insuficientes: " + insuficientes);
            System.out.println("Regulares: " + regulares);
            System.out.println("Buenos: " + buenos);
            System.out.println("Excelentes: " + excelentes);

            if (promedio <= 50) {
                System.out.println("Clasificación final: Insuficiente");
            } else if (promedio <= 70) {
                System.out.println("Clasificación final: Regular");
            } else if (promedio <= 85) {
                System.out.println("Clasificación final: Bueno");
            } else {
                System.out.println("Clasificación final: Excelente");
            }

            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }

        sc.close();
    }
}