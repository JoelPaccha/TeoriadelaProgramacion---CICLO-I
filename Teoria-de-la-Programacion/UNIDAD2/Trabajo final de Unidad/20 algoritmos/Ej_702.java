/*NIVEL DIFÍCIL
Ejercicio 702: Sistema avanzado de Control de asistencia
Una institución requiere implementar un sistema integral para administrar registros de asistencia de diferentes trabajadores. El propósito es calcular la asistencia laboral, incorporando un módulo de identificación de valores repetidos.
El programa debe administrar múltiples grupos organizados en grupos de 40 registros. Cada grupo tendrá registros individuales y deberá almacenar información correspondiente a horas trabajadas, expresada en horas.
Los valores permitidos estarán comprendidos entre 0 y 240. Se deben validar todos los datos de entrada y controlar los errores sin perder la información previamente procesada.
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

public class Ej_702 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int trabajadores = 0;
        int horas = 0;
        int anterior = -1;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 0;
        int menor = 241;
        int bajas = 0;
        int medias = 0;
        int altas = 0;
        int muyAltas = 0;
        int totalTrabajador = 0;
        int mayorTrabajador = 0;
        int menorTrabajador = 241;
        int repetidosTrabajador = 0;
        int sobreMitadTrabajador = 0;
        float promedio = 0.0f;
        float promedioTrabajador = 0.0f;
        float promedioAnterior = 0.0f;
        float mayorPromedio = 0.0f;
        float menorPromedio = 241.0f;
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
                    menor = 241;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    muyAltas = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 241;
                    grupoMayor = 0;
                    grupoMenor = 0;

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
                        repetidosTrabajador = 0;
                        sobreMitadTrabajador = 0;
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
                                repetidosTrabajador++;
                            }

                            if (horas == 0 || horas == 240) {
                                System.out.println("Valor extremo");
                                extremos++;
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
                                sobreMitadTrabajador++;
                                if (t > 1 && horas > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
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
                        porcentaje = sobreMitadTrabajador * 100f / 5;
                        System.out.println("Resultados del trabajador " + t);
                        System.out.println("Total: " + totalTrabajador + " horas");
                        System.out.println("Promedio: " + promedioTrabajador + " horas");
                        System.out.println("Mayor: " + mayorTrabajador + " horas");
                        System.out.println("Menor: " + menorTrabajador + " horas");
                        System.out.println("Valores repetidos: " + repetidosTrabajador);
                        System.out.println("Sobre la mitad: " + sobreMitadTrabajador + " (" + porcentaje + " %)");

                        if (t > 1) {
                            if (promedioTrabajador > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioTrabajador < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioTrabajador > mayorPromedio) {
                            mayorPromedio = promedioTrabajador;
                            grupoMayor = t;
                        }
                        if (promedioTrabajador < menorPromedio) {
                            menorPromedio = promedioTrabajador;
                            grupoMenor = t;
                        }
                        promedioAnterior = promedioTrabajador;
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
                System.out.println("Grupos procesados: " + trabajadores);
                System.out.println("Total procesado: " + total + " horas");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / (float) validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " horas");
                    System.out.println("Mayor valor: " + mayor + " horas");
                    System.out.println("Menor valor: " + menor + " horas");
                    System.out.println("Valores repetidos: " + repetidos);
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = bajas * 100f / validos;
                    System.out.println("Bajas: " + bajas + " (" + porcentaje + " %)");
                    porcentaje = medias * 100f / validos;
                    System.out.println("Medias: " + medias + " (" + porcentaje + " %)");
                    porcentaje = altas * 100f / validos;
                    System.out.println("Altas: " + altas + " (" + porcentaje + " %)");
                    porcentaje = muyAltas * 100f / validos;
                    System.out.println("Muy altas: " + muyAltas + " (" + porcentaje + " %)");
                    if (promedio <= 60) {
                        System.out.println("Clasificación final: Baja");
                    } else if (promedio <= 120) {
                        System.out.println("Clasificación final: Media");
                    } else if (promedio <= 180) {
                        System.out.println("Clasificación final: Alta");
                    } else {
                        System.out.println("Clasificación final: Muy alta");
                    }
                    System.out.println("Grupo con mayor promedio: Trabajador " + grupoMayor + " (" + mayorPromedio + " horas)");
                    System.out.println("Grupo con menor promedio: Trabajador " + grupoMenor + " (" + menorPromedio + " horas)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " horas");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}