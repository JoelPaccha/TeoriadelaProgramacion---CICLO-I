/*NIVEL MEDIO
Ejercicio 254: Administración de una academia
Una organización necesita desarrollar un sistema para administrar evaluaciones, pertenecientes a diferentes participantes. El programa debe medir el progreso de aprendizaje y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de participantes que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a nivel alcanzado, expresado en puntos.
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

public class Ej_254 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;
        while (O == 1) {
            int participantes = 0;
            int nivel = 0;
            int anterior = -1;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 0;
            int menor = 101;
            int iniciales = 0;
            int basicos = 0;
            int intermedios = 0;
            int avanzados = 0;
            int totalParticipante = 0;
            int mayorParticipante = 0;
            int menorParticipante = 101;
            float promedio = 0.0f;
            float promedioParticipante = 0.0f;
            System.out.println("Ingrese el número de participantes");
            participantes = sc.nextInt();
            while (participantes <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                participantes = sc.nextInt();
            }
            for (int p = 1; p <= participantes; p++) {
                totalParticipante = 0;
                mayorParticipante = 0;
                menorParticipante = 101;
                anterior = -1;
                System.out.println("Participante " + p);
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (puntos)");
                    nivel = sc.nextInt();
                    while (nivel < 0 || nivel > 100) {
                        System.out.println("Dato inválido, debe estar entre 0 y 100");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        nivel = sc.nextInt();
                    }
                    validos++;
                    if (nivel == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }
                    if (nivel <= 25) {
                        categoria = 1;
                    } else if (nivel <= 50) {
                        categoria = 2;
                    } else if (nivel <= 75) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }
                    switch (categoria) {
                        case 1:
                            System.out.println("Nivel: Inicial");
                            iniciales++;
                            break;
                        case 2:
                            System.out.println("Nivel: Básico");
                            basicos++;
                            break;
                        case 3:
                            System.out.println("Nivel: Intermedio");
                            intermedios++;
                            break;
                        case 4:
                            avanzados++;
                            if (nivel > 90) {
                                System.out.println("Nivel: Avanzado - SOBRESALIENTE");
                            } else {
                                System.out.println("Nivel: Avanzado");
                            }
                            break;
                    }
                    if (nivel >= 70) {
                        System.out.println("Aprobado");
                    } else {
                        System.out.println("Reprobado");
                    }
                    totalParticipante = totalParticipante + nivel;
                    total = total + nivel;
                    if (nivel > mayorParticipante) {
                        mayorParticipante = nivel;
                    }
                    if (nivel < menorParticipante) {
                        menorParticipante = nivel;
                    }
                    if (nivel > mayor) {
                        mayor = nivel;
                    }
                    if (nivel < menor) {
                        menor = nivel;
                    }
                    anterior = nivel;
                }
                promedioParticipante = totalParticipante / 5f;
                System.out.println("Resultados del participante " + p);
                System.out.println("Total: " + totalParticipante + " puntos");
                System.out.println("Promedio: " + promedioParticipante + " puntos");
                System.out.println("Mayor: " + mayorParticipante + " puntos");
                System.out.println("Menor: " + menorParticipante + " puntos");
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
            System.out.println("Iniciales: " + iniciales);
            System.out.println("Básicos: " + basicos);
            System.out.println("Intermedios: " + intermedios);
            System.out.println("Avanzados: " + avanzados);
            if (promedio <= 25) {
                System.out.println("Clasificación final: Inicial");
            } else if (promedio <= 50) {
                System.out.println("Clasificación final: Básico");
            } else if (promedio <= 75) {
                System.out.println("Clasificación final: Intermedio");
            } else {
                System.out.println("Clasificación final: Avanzado");
            }
            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }
        sc.close();
    }
}