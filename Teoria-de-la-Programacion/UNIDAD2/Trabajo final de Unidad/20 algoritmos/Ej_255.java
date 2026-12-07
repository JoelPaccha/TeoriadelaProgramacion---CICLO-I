/*NIVEL MEDIO
Ejercicio 255: Sistema de distribución logística
Una organización necesita desarrollar un sistema para administrar entregas, pertenecientes a diferentes repartidores. El programa debe evaluar el cumplimiento de entregas y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de repartidores que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a entregas realizadas, expresado en paquetes.
El algoritmo debe validar que los datos ingresados se encuentren entre 0 y 500. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_255 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;
        while (O == 1) {
            int repartidores = 0;
            int entregas = 0;
            int anterior = -1;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 0;
            int menor = 501;
            int bajos = 0;
            int medios = 0;
            int altos = 0;
            int muyAltos = 0;
            int totalRepartidor = 0;
            int mayorRepartidor = 0;
            int menorRepartidor = 501;
            float promedio = 0.0f;
            float promedioRepartidor = 0.0f;
            System.out.println("Ingrese el número de repartidores");
            repartidores = sc.nextInt();
            while (repartidores <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                repartidores = sc.nextInt();
            }
            for (int r = 1; r <= repartidores; r++) {
                totalRepartidor = 0;
                mayorRepartidor = 0;
                menorRepartidor = 501;
                anterior = -1;
                System.out.println("Repartidor " + r);
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (paquetes)");
                    entregas = sc.nextInt();
                    while (entregas < 0 || entregas > 500) {
                        System.out.println("Dato inválido, debe estar entre 0 y 500");
                        rechazados++;
                        System.out.println("Ingrese registro " + i + " nuevamente");
                        entregas = sc.nextInt();
                    }
                    validos++;
                    if (entregas == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }
                    if (entregas <= 125) {
                        categoria = 1;
                    } else if (entregas <= 250) {
                        categoria = 2;
                    } else if (entregas <= 375) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }
                    switch (categoria) {
                        case 1:
                            System.out.println("Cumplimiento: Bajo");
                            bajos++;
                            break;
                        case 2:
                            System.out.println("Cumplimiento: Medio");
                            medios++;
                            break;
                        case 3:
                            System.out.println("Cumplimiento: Alto");
                            altos++;
                            break;
                        case 4:
                            muyAltos++;
                            if (entregas > 450) {
                                System.out.println("Cumplimiento: Muy alto - META SUPERADA");
                            } else {
                                System.out.println("Cumplimiento: Muy alto");
                            }
                            break;
                    }
                    if (entregas >= 250) {
                        System.out.println("Cumple la meta");
                    } else {
                        System.out.println("No cumple la meta");
                    }
                    totalRepartidor = totalRepartidor + entregas;
                    total = total + entregas;
                    if (entregas > mayorRepartidor) {
                        mayorRepartidor = entregas;
                    }
                    if (entregas < menorRepartidor) {
                        menorRepartidor = entregas;
                    }
                    if (entregas > mayor) {
                        mayor = entregas;
                    }
                    if (entregas < menor) {
                        menor = entregas;
                    }
                    anterior = entregas;
                }
                promedioRepartidor = totalRepartidor / 5f;
                System.out.println("Resultados del repartidor " + r);
                System.out.println("Total: " + totalRepartidor + " paquetes");
                System.out.println("Promedio: " + promedioRepartidor + " paquetes");
                System.out.println("Mayor: " + mayorRepartidor + " paquetes");
                System.out.println("Menor: " + menorRepartidor + " paquetes");
            }
            promedio = (float) total / validos;
            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " paquetes");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " paquetes");
            System.out.println("Mayor valor: " + mayor + " paquetes");
            System.out.println("Menor valor: " + menor + " paquetes");
            System.out.println("Bajos: " + bajos);
            System.out.println("Medios: " + medios);
            System.out.println("Altos: " + altos);
            System.out.println("Muy altos: " + muyAltos);
            if (promedio <= 125) {
                System.out.println("Clasificación final: Bajo");
            } else if (promedio <= 250) {
                System.out.println("Clasificación final: Medio");
            } else if (promedio <= 375) {
                System.out.println("Clasificación final: Alto");
            } else {
                System.out.println("Clasificación final: Muy alto");
            }
            System.out.println("Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }
        sc.close();
    }
}