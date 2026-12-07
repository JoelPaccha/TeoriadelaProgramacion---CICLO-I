/*NIVEL DIFÍCIL
Ejercicio 699: Sistema avanzado de Sistema hospitalario
Una institución requiere implementar un sistema integral para administrar registros médicos de diferentes pacientes. El propósito es clasificar los registros de atención, incorporando un módulo de identificación de valores repetidos.
El programa debe administrar múltiples grupos organizados en grupos de 40 registros. Cada grupo tendrá registros individuales y deberá almacenar información correspondiente a nivel de prioridad, expresada en puntos.
Los valores permitidos estarán comprendidos entre 1 y 100. Se deben validar todos los datos de entrada y controlar los errores sin perder la información previamente procesada.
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

public class Ej_699 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int pacientes = 0;
        int prioridad = 0;
        int anterior = 0;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 1;
        int menor = 101;
        int bajas = 0;
        int medias = 0;
        int altas = 0;
        int urgentes = 0;
        int totalPaciente = 0;
        int mayorPaciente = 1;
        int menorPaciente = 101;
        int repetidosPaciente = 0;
        int sobreMitadPaciente = 0;
        float promedio = 0.0f;
        float promedioPaciente = 0.0f;
        float promedioAnterior = 0.0f;
        float mayorPromedio = 0.0f;
        float menorPromedio = 101.0f;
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
                    mayor = 1;
                    menor = 101;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    urgentes = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 101;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de pacientes");
                    pacientes = sc.nextInt();
                    while (pacientes <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        pacientes = sc.nextInt();
                    }

                    for (int p = 1; p <= pacientes; p++) {
                        totalPaciente = 0;
                        mayorPaciente = 1;
                        menorPaciente = 101;
                        repetidosPaciente = 0;
                        sobreMitadPaciente = 0;
                        anterior = 0;
                        System.out.println("Paciente " + p);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (puntos de prioridad)");
                            prioridad = sc.nextInt();
                            while (prioridad < 1 || prioridad > 100) {
                                System.out.println("Dato inválido, debe estar entre 1 y 100");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                prioridad = sc.nextInt();
                            }
                            validos++;

                            if (prioridad == anterior) {
                                System.out.println("Valor repetido");
                                repetidos++;
                                repetidosPaciente++;
                            }

                            if (prioridad == 1 || prioridad == 100) {
                                System.out.println("Valor extremo");
                                extremos++;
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
                                        System.out.println("Prioridad: Urgente - CRÍTICO");
                                    } else {
                                        System.out.println("Prioridad: Urgente");
                                    }
                                    break;
                            }

                            if (prioridad >= 50) {
                                System.out.println("Requiere atención pronto");
                                sobreMitadPaciente++;
                                if (p > 1 && prioridad > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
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
                        porcentaje = sobreMitadPaciente * 100f / 5;
                        System.out.println("Resultados del paciente " + p);
                        System.out.println("Total: " + totalPaciente + " puntos");
                        System.out.println("Promedio: " + promedioPaciente + " puntos");
                        System.out.println("Mayor: " + mayorPaciente + " puntos");
                        System.out.println("Menor: " + menorPaciente + " puntos");
                        System.out.println("Valores repetidos: " + repetidosPaciente);
                        System.out.println("Sobre la mitad: " + sobreMitadPaciente + " (" + porcentaje + " %)");

                        if (p > 1) {
                            if (promedioPaciente > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioPaciente < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioPaciente > mayorPromedio) {
                            mayorPromedio = promedioPaciente;
                            grupoMayor = p;
                        }
                        if (promedioPaciente < menorPromedio) {
                            menorPromedio = promedioPaciente;
                            grupoMenor = p;
                        }
                        promedioAnterior = promedioPaciente;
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
                System.out.println("Grupos procesados: " + pacientes);
                System.out.println("Total procesado: " + total + " puntos");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / (float) validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " puntos");
                    System.out.println("Mayor valor: " + mayor + " puntos");
                    System.out.println("Menor valor: " + menor + " puntos");
                    System.out.println("Valores repetidos: " + repetidos);
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = bajas * 100f / validos;
                    System.out.println("Bajas: " + bajas + " (" + porcentaje + " %)");
                    porcentaje = medias * 100f / validos;
                    System.out.println("Medias: " + medias + " (" + porcentaje + " %)");
                    porcentaje = altas * 100f / validos;
                    System.out.println("Altas: " + altas + " (" + porcentaje + " %)");
                    porcentaje = urgentes * 100f / validos;
                    System.out.println("Urgentes: " + urgentes + " (" + porcentaje + " %)");
                    if (promedio <= 25) {
                        System.out.println("Clasificación final: Baja");
                    } else if (promedio <= 50) {
                        System.out.println("Clasificación final: Media");
                    } else if (promedio <= 75) {
                        System.out.println("Clasificación final: Alta");
                    } else {
                        System.out.println("Clasificación final: Urgente");
                    }
                    System.out.println("Grupo con mayor promedio: Paciente " + grupoMayor + " (" + mayorPromedio + " puntos)");
                    System.out.println("Grupo con menor promedio: Paciente " + grupoMenor + " (" + menorPromedio + " puntos)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " puntos");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}