/*NIVEL MEDIO
Ejercicio 252: Control de asistencia
Una organización necesita desarrollar un sistema para administrar registros de asistencia, pertenecientes a diferentes trabajadores. El programa debe calcular la asistencia laboral y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de trabajadores que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a horas trabajadas, expresado en horas.
El algoritmo debe validar que los datos ingresados se encuentren entre 0 y 240. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_252 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;
        while (O == 1) {
            int trabajadores = 0;
            int horas = 0;
            int anterior = -1;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 0;
            int menor = 241;
            int bajas = 0;
            int medias = 0;
            int altas = 0;
            int muyAltas = 0;
            int totalTrabajador = 0;
            int mayorTrabajador = 0;
            int menorTrabajador = 241;
            float promedio = 0.0f;
            float promedioTrabajador = 0.0f;
            System.out.println("Ingrese el número de trabajadores");
            trabajadores = sc.nextInt();
            while (trabajadores <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                trabajadores = sc.nextInt();
            }
            for (int t = 1; t <= trabajadores; t++) {
                totalTrabajador = 0;
                mayorTrabajador = 0;
                menorTrabajador = 241;
                anterior = -1;
                System.out.println("Trabajador " + t);
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (horas)");
                    horas = sc.nextInt();
                    while (horas < 0 || horas > 240) {
                        System.out.println("Dato inválido, debe estar entre 0 y 240");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        horas = sc.nextInt();
                    }
                    validos++;
                    if (horas == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }
                    if (horas <= 60) {
                        categoria = 1;
                    } else if (horas <= 120) {
                        categoria = 2;
                    } else if (horas <= 180) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }
                    switch (categoria) {
                        case 1:
                            System.out.println("Asistencia: Baja");
                            bajas++;
                            break;
                        case 2:
                            System.out.println("Asistencia: Media");
                            medias++;
                            break;
                        case 3:
                            System.out.println("Asistencia: Alta");
                            altas++;
                            break;
                        case 4:
                            muyAltas++;
                            if (horas > 216) {
                                System.out.println("Asistencia: Muy alta - SOBRECARGA");
                            } else {
                                System.out.println("Asistencia: Muy alta");
                            }
                            break;
                    }
                    if (horas >= 120) {
                        System.out.println("Cumple la asistencia mínima");
                    } else {
                        System.out.println("No cumple la asistencia mínima");
                    }
                    totalTrabajador = totalTrabajador + horas;
                    total = total + horas;
                    if (horas > mayorTrabajador) {
                        mayorTrabajador = horas;
                    }
                    if (horas < menorTrabajador) {
                        menorTrabajador = horas;
                    }
                    if (horas > mayor) {
                        mayor = horas;
                    }
                    if (horas < menor) {
                        menor = horas;
                    }
                    anterior = horas;
                }
                promedioTrabajador = totalTrabajador / 5f;
                System.out.println("Resultados del trabajador " + t);
                System.out.println("Total: " + totalTrabajador + " horas");
                System.out.println("Promedio: " + promedioTrabajador + " horas");
                System.out.println("Mayor: " + mayorTrabajador + " horas");
                System.out.println("Menor: " + menorTrabajador + " horas");
            }
            promedio = (float) total / validos;
            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " horas");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " horas");
            System.out.println("Mayor valor: " + mayor + " horas");
            System.out.println("Menor valor: " + menor + " horas");
            System.out.println("Bajas: " + bajas);
            System.out.println("Medias: " + medias);
            System.out.println("Altas: " + altas);
            System.out.println("Muy altas: " + muyAltas);
            if (promedio <= 60) {
                System.out.println("Clasificación final: Baja");
            } else if (promedio <= 120) {
                System.out.println("Clasificación final: Media");
            } else if (promedio <= 180) {
                System.out.println("Clasificación final: Alta");
            } else {
                System.out.println("Clasificación final: Muy alta");
            }
            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }
        sc.close();
    }
}