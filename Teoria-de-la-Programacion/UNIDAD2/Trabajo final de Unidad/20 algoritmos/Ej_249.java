/*NIVEL MEDIO
Ejercicio 249: Sistema hospitalario
Una organización necesita desarrollar un sistema para administrar registros médicos, pertenecientes a diferentes pacientes. El programa debe clasificar los registros de atención y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de pacientes que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a nivel de prioridad, expresado en puntos.
El algoritmo debe validar que los datos ingresados se encuentren entre 1 y 100. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_249 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;

        while (O == 1) {
            int pacientes = 0;
            int prioridad = 0;
            int anterior = 0;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 0;
            int menor = 101;
            int bajas = 0;
            int medias = 0;
            int altas = 0;
            int urgentes = 0;
            int totalPaciente = 0;
            int mayorPaciente = 0;
            int menorPaciente = 101;
            float promedio = 0.0f;
            float promedioPaciente = 0.0f;

            System.out.println("Ingrese el número de pacientes");
            pacientes = sc.nextInt();
            while (pacientes <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                pacientes = sc.nextInt();
            }

            for (int p = 1; p <= pacientes; p++) {
                totalPaciente = 0;
                mayorPaciente = 0;
                menorPaciente = 101;
                anterior = 0;
                System.out.println("Paciente " + p);

                for (int i = 1; i <= 5; i++) {
                    System.out.println(
                        "Ingrese registro " + i + " (puntos de prioridad)");
                    prioridad = sc.nextInt();
                    while (prioridad < 1 || prioridad > 100) {
                        System.out.println(
                                "Dato inválido, debe estar entre 1 y 100");
                        rechazados++;
                        System.out.println(
                                "Ingrese registro " + i + " nuevamente");
                        prioridad = sc.nextInt();
                    }
                    validos++;

                    if (prioridad == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }

                    if (prioridad <= 25) {
                        categoria = 1;
                    } else if (prioridad <= 50) {
                        categoria = 2;
                    } else if (prioridad <= 75) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Prioridad: Baja");
                            bajas++;
                            break;
                        case 2:
                            System.out.println("Prioridad: Media");
                            medias++;
                            break;
                        case 3:
                            System.out.println("Prioridad: Alta");
                            altas++;
                            break;
                        case 4:
                            urgentes++;
                            if (prioridad > 90) {
                                System.out.println(
                                        "Prioridad: Urgente - CRÍTICO");
                            } else {
                                System.out.println("Prioridad: Urgente");
                            }
                            break;
                    }

                    if (prioridad >= 50) {
                        System.out.println("Requiere atención pronto");
                    } else {
                        System.out.println("Puede esperar");
                    }

                    totalPaciente = totalPaciente + prioridad;
                    total = total + prioridad;

                    if (prioridad > mayorPaciente) {
                        mayorPaciente = prioridad;
                    }
                    if (prioridad < menorPaciente) {
                        menorPaciente = prioridad;
                    }
                    if (prioridad > mayor) {
                        mayor = prioridad;
                    }
                    if (prioridad < menor) {
                        menor = prioridad;
                    }

                    anterior = prioridad;
                }

                promedioPaciente = totalPaciente / 5f;
                System.out.println("Resultados del paciente " + p);
                System.out.println("Total: " + totalPaciente + " puntos");
                System.out.println("Promedio: " + promedioPaciente + " puntos");
                System.out.println("Mayor: " + mayorPaciente + " puntos");
                System.out.println("Menor: " + menorPaciente + " puntos");
            }

            promedio = (float) total / validos;

            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " puntos");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " puntos");
            System.out.println("Mayor valor: " + mayor + " puntos");
            System.out.println("Menor valor: " + menor + " puntos");
            System.out.println("Bajas: " + bajas);
            System.out.println("Medias: " + medias);
            System.out.println("Altas: " + altas);
            System.out.println("Urgentes: " + urgentes);

            if (promedio <= 25) {
                System.out.println("Clasificación final: Baja");
            } else if (promedio <= 50) {
                System.out.println("Clasificación final: Media");
            } else if (promedio <= 75) {
                System.out.println("Clasificación final: Alta");
            } else {
                System.out.println("Clasificación final: Urgente");
            }

            System.out.println(
                    "Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }

        sc.close();
    }
}