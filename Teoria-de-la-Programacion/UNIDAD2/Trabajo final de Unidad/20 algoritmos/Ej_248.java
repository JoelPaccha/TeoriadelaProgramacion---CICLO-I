/*NIVEL MEDIO
Ejercicio 248: Control de consumo eléctrico
Una organización necesita desarrollar un sistema para administrar registros de consumo, pertenecientes a diferentes medidores. El programa debe analizar el consumo energético y realizar la siguiente actividad: identificación de valores repetidos.
El sistema deberá solicitar la cantidad de medidores que se van a procesar y posteriormente registrar grupos de 40 registros. Para cada registro deberá capturar un valor correspondiente a consumo, expresado en kilovatios hora.
El algoritmo debe validar que los datos ingresados se encuentren entre 1 y 1000. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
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

public class Ej_248 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int O = 1;

        while (O == 1) {
            int medidores = 0;
            int consumo = 0;
            int anterior = 0;
            int categoria = 0;
            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int repetidos = 0;
            int mayor = 0;
            int menor = 1001;
            int bajos = 0;
            int medios = 0;
            int altos = 0;
            int muyAltos = 0;
            int totalMedidor = 0;
            int mayorMedidor = 0;
            int menorMedidor = 1001;
            float promedio = 0.0f;
            float promedioMedidor = 0.0f;

            System.out.println("Ingrese el número de medidores");
            medidores = sc.nextInt();
            while (medidores <= 0) {
                System.out.println("Número inválido, ingrese de nuevo");
                medidores = sc.nextInt();
            }

            for (int m = 1; m <= medidores; m++) {
                totalMedidor = 0;
                mayorMedidor = 0;
                menorMedidor = 1001;
                anterior = 0;
                System.out.println("Medidor " + m + " ");

                for (int i = 1; i <= 5; i++) {
                    System.out.println("Ingrese registro " + i + " (kWh)");
                    consumo = sc.nextInt();
                    while (consumo < 1 || consumo > 1000) {
                        System.out.println(
                                "Dato inválido, debe estar entre 1 y 1000");
                        rechazados++;
                        System.out.println(
                                "Ingrese registro " + i + " nuevamente");
                        consumo = sc.nextInt();
                    }
                    validos++;

                    if (consumo == anterior) {
                        System.out.println("Valor repetido");
                        repetidos++;
                    }

                    if (consumo <= 250) {
                        categoria = 1;
                    } else if (consumo <= 500) {
                        categoria = 2;
                    } else if (consumo <= 750) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Clasificación: Bajo");
                            bajos++;
                            break;
                        case 2:
                            System.out.println("Clasificación: Medio");
                            medios++;
                            break;
                        case 3:
                            System.out.println("Clasificación: Alto");
                            altos++;
                            break;
                        case 4:
                            muyAltos++;
                            if (consumo > 900) {
                                System.out.println(
                                        "Clasificación: Muy alto - CRÍTICO");
                            } else {
                                System.out.println("Clasificación: Muy alto");
                            }
                            break;
                    }

                    if (consumo >= 500) {
                        System.out.println("Está por encima de la mitad");
                    } else {
                        System.out.println("Está por debajo de la mitad");
                    }

                    totalMedidor = totalMedidor + consumo;
                    total = total + consumo;

                    if (consumo > mayorMedidor) {
                        mayorMedidor = consumo;
                    }
                    if (consumo < menorMedidor) {
                        menorMedidor = consumo;
                    }
                    if (consumo > mayor) {
                        mayor = consumo;
                    }
                    if (consumo < menor) {
                        menor = consumo;
                    }

                    anterior = consumo;
                }

                promedioMedidor = totalMedidor / 5f;
                System.out.println("Resultados del medidor " + m);
                System.out.println("Total: " + totalMedidor + " kWh");
                System.out.println("Promedio: " + promedioMedidor + " kWh");
                System.out.println("Mayor: " + mayorMedidor + " kWh");
                System.out.println("Menor: " + menorMedidor + " kWh");
            }

            promedio = (float) total / validos;

            System.out.println(" INFORME GENERAL ");
            System.out.println("Total procesado: " + total + " kWh");
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Valores repetidos: " + repetidos);
            System.out.println("Promedio: " + promedio + " kWh");
            System.out.println("Mayor valor: " + mayor + " kWh");
            System.out.println("Menor valor: " + menor + " kWh");
            System.out.println("Bajos: " + bajos);
            System.out.println("Medios: " + medios);
            System.out.println("Altos: " + altos);
            System.out.println("Muy altos: " + muyAltos);

            if (promedio <= 250) {
                System.out.println("Clasificación final: Bajo");
            } else if (promedio <= 500) {
                System.out.println("Clasificación final: Medio");
            } else if (promedio <= 750) {
                System.out.println("Clasificación final: Alto");
            } else {
                System.out.println("Clasificación final: Muy alto");
            }

            System.out.println(
                    "Presione 1 si quiere seguir, otro número para salir");
            O = sc.nextInt();
        }

        sc.close();
    }
}