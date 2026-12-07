/*NIVEL DIFÍCIL
Ejercicio 705: Sistema avanzado de Sistema de distribución logística
Una institución requiere implementar un sistema integral para administrar entregas de diferentes repartidores. El propósito es evaluar el cumplimiento de entregas, incorporando un módulo de identificación de valores repetidos.
El programa debe administrar múltiples grupos organizados en grupos de 40 registros. Cada grupo tendrá registros individuales y deberá almacenar información correspondiente a entregas realizadas, expresada en paquetes.
Los valores permitidos estarán comprendidos entre 0 y 500. Se deben validar todos los datos de entrada y controlar los errores sin perder la información previamente procesada.
Diseñe un sistema de clasificación mediante condicionales simples, dobles y múltiples. Las condiciones deberán estar anidadas para determinar diferentes categorías dependiendo del resultado obtenido, el grupo al que pertenece el registro y las condiciones de operación.
Utilice ciclos Para para recorrer todos los grupos y sus registros. Implemente un ciclo Mientras para controlar el ingreso y la validación de datos, así como un ciclo Hacer-Mientras para administrar el menú interactivo y permitir repetir operaciones hasta que el usuario decida finalizar.
Incorpore ciclos repetitivos anidados para procesar simultáneamente los grupos y sus respectivos registros. El programa deberá detectar valores extremos, comparar resultados entre grupos, calcular acumuladores independientes, identificar registros que cumplen condiciones especiales y generar estadísticas parciales.
Al finalizar cada grupo, genere un informe parcial. Al finalizar todo el proceso, presente un informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, registros rechazados y comparación de resultados entre grupos.
El sistema deberá permitir consultar nuevamente los resultados, realizar otra ejecución y finalizar de manera controlada. Evite divisiones entre cero, errores de límites, contadores incorrectos y acumulaciones inconsistentes.
💡 PISTAS TÉCNICAS PARA RESOLVER
    • Diseña primero la estructura general del algoritmo. Separa mentalmente el procesamiento de grupos, registros y generación de informes.
    • Identifica las variables globales y locales que necesitas. Utiliza acumuladores independientes para evitar mezclar resultados de diferentes grupos.
    • Establece un mecanismo de validación que impida procesar información incorrecta y permita volver a solicitar los datos.
    • Construye una tabla de decisiones para determinar qué condiciones deben evaluarse primero y cuáles dependen de resultados anteriores.
    • Utiliza condicionales múltiples para las clasificaciones y condicionales anidadas para resolver situaciones que dependan de más de un criterio.
    • Planifica el ciclo Para exterior para recorrer los grupos y el ciclo interior para procesar sus registros. Controla cuidadosamente los límites.
    • Implemente Mientras para gestionar condiciones de continuidad y Hacer...Mientras para controlar un menú que deba mostrarse al menos una vez.
    • Analiza qué procesos requieren ciclos anidados y evita modificar accidentalmente las variables de control de los ciclos exteriores.
    • Considera almacenar los resultados parciales antes de calcular los resultados generales. Esto facilitará las comparaciones entre grupos.
    • Controla los casos especiales: división para cero, grupos vacíos, valores extremos, datos inválidos y ausencia de registros.
    • Comprueba que los máximos y mínimos se inicialicen correctamente y que los porcentajes utilicen el total adecuado.
    • Realiza pruebas de escritorio con datos normales, extremos e incorrectos antes de implementar el programa.
    • Organiza el código en funciones o procedimientos para separar validación, clasificación, procesamiento y generación de reportes.
    • Verifica que los ciclos tengan condiciones de terminación claras y que no existan iteraciones infinitas. */

import java.util.Scanner;

public class Ej_705 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int repartidores = 0;
        int entregas = 0;
        int anterior = -1;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 0;
        int menor = 501;
        int bajos = 0;
        int medios = 0;
        int altos = 0;
        int muyAltos = 0;
        int totalRepartidor = 0;
        int mayorRepartidor = 0;
        int menorRepartidor = 501;
        int repetidosRepartidor = 0;
        int sobreMitadRepartidor = 0;
        float promedio = 0.0f;
        float promedioRepartidor = 0.0f;
        float promedioAnterior = 0.0f;
        float mayorPromedio = 0.0f;
        float menorPromedio = 501.0f;
        int grupoMayor = 0;
        int grupoMenor = 0;
        float porcentaje = 0.0f;

        do {
            System.out.println("MENÚ PRINCIPAL");
            System.out.println("1. Procesar grupos");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.println("Ingrese una opción");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    total = 0;
                    validos = 0;
                    rechazados = 0;
                    repetidos = 0;
                    extremos = 0;
                    mayor = 0;
                    menor = 501;
                    bajos = 0;
                    medios = 0;
                    altos = 0;
                    muyAltos = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 501;
                    grupoMayor = 0;
                    grupoMenor = 0;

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
                        repetidosRepartidor = 0;
                        sobreMitadRepartidor = 0;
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
                                repetidosRepartidor++;
                            }

                            if (entregas == 0 || entregas == 500) {
                                System.out.println("Valor extremo");
                                extremos++;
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
                                sobreMitadRepartidor++;
                                if (r > 1 && entregas > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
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
                        porcentaje = sobreMitadRepartidor * 100f / 5;
                        System.out.println("Resultados del repartidor " + r);
                        System.out.println("Total: " + totalRepartidor + " paquetes");
                        System.out.println("Promedio: " + promedioRepartidor + " paquetes");
                        System.out.println("Mayor: " + mayorRepartidor + " paquetes");
                        System.out.println("Menor: " + menorRepartidor + " paquetes");
                        System.out.println("Valores repetidos: " + repetidosRepartidor);
                        System.out.println("Sobre la mitad: " + sobreMitadRepartidor + " (" + porcentaje + " %)");

                        if (r > 1) {
                            if (promedioRepartidor > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioRepartidor < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioRepartidor > mayorPromedio) {
                            mayorPromedio = promedioRepartidor;
                            grupoMayor = r;
                        }
                        if (promedioRepartidor < menorPromedio) {
                            menorPromedio = promedioRepartidor;
                            grupoMenor = r;
                        }
                        promedioAnterior = promedioRepartidor;
                    }
                    procesado = 1;
                    break;
                case 2:
                    if (procesado == 0) {
                        System.out.println("No hay resultados, primero procese los grupos");
                    }
                    break;
                case 3:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }

            if ((opcion == 1 || opcion == 2) && procesado == 1) {
                System.out.println(" INFORME GENERAL ");
                System.out.println("Grupos procesados: " + repartidores);
                System.out.println("Total procesado: " + total + " paquetes");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / (float) validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " paquetes");
                    System.out.println("Mayor valor: " + mayor + " paquetes");
                    System.out.println("Menor valor: " + menor + " paquetes");
                    System.out.println("Valores repetidos: " + repetidos);
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = bajos * 100f / validos;
                    System.out.println("Bajos: " + bajos + " (" + porcentaje + " %)");
                    porcentaje = medios * 100f / validos;
                    System.out.println("Medios: " + medios + " (" + porcentaje + " %)");
                    porcentaje = altos * 100f / validos;
                    System.out.println("Altos: " + altos + " (" + porcentaje + " %)");
                    porcentaje = muyAltos * 100f / validos;
                    System.out.println("Muy altos: " + muyAltos + " (" + porcentaje + " %)");
                    if (promedio <= 125) {
                        System.out.println("Clasificación final: Bajo");
                    } else if (promedio <= 250) {
                        System.out.println("Clasificación final: Medio");
                    } else if (promedio <= 375) {
                        System.out.println("Clasificación final: Alto");
                    } else {
                        System.out.println("Clasificación final: Muy alto");
                    }
                    System.out.println("Grupo con mayor promedio: Repartidor " + grupoMayor + " (" + mayorPromedio + " paquetes)");
                    System.out.println("Grupo con menor promedio: Repartidor " + grupoMenor + " (" + menorPromedio + " paquetes)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " paquetes");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}