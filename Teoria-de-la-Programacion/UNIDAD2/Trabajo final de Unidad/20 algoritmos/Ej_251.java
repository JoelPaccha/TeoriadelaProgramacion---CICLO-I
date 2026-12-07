/*NIVEL MEDIO
Ejercicio 251: Sistema de reservaciones hoteleras
Una organización necesita desarrollar un sistema para administrar reservaciones, pertenecientes a diferentes huéspedes. El programa debe administrar las reservas y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de huéspedes que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a noches reservadas, expresado en noches.
El algoritmo debe validar que los datos ingresados se encuentren entre 1 y 30. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_251 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;
        while (O == 1) {
            int huespedes = 0;
            int noches = 0;
            int anterior = 0;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 1;
            int menor = 31;
            int cortas = 0;
            int medias = 0;
            int largas = 0;
            int extendidas = 0;
            int totalHuesped = 0;
            int mayorHuesped = 1;
            int menorHuesped = 31;
            float promedio = 0.0f;
            float promedioHuesped = 0.0f;
            System.out.println("Ingrese el número de huéspedes");
            huespedes = sc.nextInt();
            while (huespedes <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                huespedes = sc.nextInt();
            }
            for (int h = 1; h <= huespedes; h++) {
                totalHuesped = 0;
                mayorHuesped = 1;
                menorHuesped = 31;
                anterior = 0;
                System.out.println("Huésped " + h);
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (noches)");
                    noches = sc.nextInt();
                    while (noches < 1 || noches > 30) {
                        System.out.println("Dato inválido, debe estar entre 1 y 30");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        noches = sc.nextInt();
                    }
                    validos++;
                    if (noches == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }
                    if (noches <= 3) {
                        categoria = 1;
                    } else if (noches <= 7) {
                        categoria = 2;
                    } else if (noches <= 15) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }
                    switch (categoria) {
                        case 1:
                            System.out.println("Estancia: Corta");
                            cortas++;
                            break;
                        case 2:
                            System.out.println("Estancia: Media");
                            medias++;
                            break;
                        case 3:
                            System.out.println("Estancia: Larga");
                            largas++;
                            break;
                        case 4:
                            extendidas++;
                            if (noches > 25) {
                                System.out.println("Estancia: Extendida - ESTANCIA PROLONGADA");
                            } else {
                                System.out.println("Estancia: Extendida");
                            }
                            break;
                    }
                    if (noches >= 15) {
                        System.out.println("Aplica descuento");
                    } else {
                        System.out.println("Tarifa normal");
                    }
                    totalHuesped = totalHuesped + noches;
                    total = total + noches;
                    if (noches > mayorHuesped) {
                        mayorHuesped = noches;
                    }
                    if (noches < menorHuesped) {
                        menorHuesped = noches;
                    }
                    if (noches > mayor) {
                        mayor = noches;
                    }
                    if (noches < menor) {
                        menor = noches;
                    }
                    anterior = noches;
                }
                promedioHuesped = totalHuesped / 5f;
                System.out.println("Resultados del huésped " + h);
                System.out.println("Total: " + totalHuesped + " noches");
                System.out.println("Promedio: " + promedioHuesped + " noches");
                System.out.println("Mayor: " + mayorHuesped + " noches");
                System.out.println("Menor: " + menorHuesped + " noches");
            }
            promedio = (float) total / validos;
            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " noches");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " noches");
            System.out.println("Mayor valor: " + mayor + " noches");
            System.out.println("Menor valor: " + menor + " noches");
            System.out.println("Cortas: " + cortas);
            System.out.println("Medias: " + medias);
            System.out.println("Largas: " + largas);
            System.out.println("Extendidas: " + extendidas);
            if (promedio <= 3) {
                System.out.println("Clasificación final: Corta");
            } else if (promedio <= 7) {
                System.out.println("Clasificación final: Media");
            } else if (promedio <= 15) {
                System.out.println("Clasificación final: Larga");
            } else {
                System.out.println("Clasificación final: Extendida");
            }
            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }
        sc.close();
    }
}