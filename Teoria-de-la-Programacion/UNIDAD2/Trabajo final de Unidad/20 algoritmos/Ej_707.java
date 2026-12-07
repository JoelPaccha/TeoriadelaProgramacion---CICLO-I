/*NIVEL DIFÍCIL
Ejercicio 707: Sistema avanzado de Control de ventas comerciales
Una institución requiere implementar un sistema integral para administrar ventas de diferentes vendedores. El propósito es analizar el rendimiento comercial, incorporando un módulo de evaluación de metas.
El programa debe administrar múltiples grupos organizados en grupos de 40 registros. Cada grupo tendrá registros individuales y deberá almacenar información correspondiente a total vendido, expresada en dólares.
Los valores permitidos estarán comprendidos entre 100 y 5000. Se deben validar todos los datos de entrada y controlar los errores sin perder la información previamente procesada.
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

public class Ej_707 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int vendedores = 0;
        float venta = 0.0f;
        int categoria = 0;
        float total = 0.0f;
        int validos = 0;
        int rechazados = 0;
        int metas = 0;
        int noMetas = 0;
        int extremos = 0;
        float mayor = 100.0f;
        float menor = 5001.0f;
        int bajas = 0;
        int regulares = 0;
        int buenas = 0;
        int excelentes = 0;
        float totalVendedor = 0.0f;
        float mayorVendedor = 100.0f;
        float menorVendedor = 5001.0f;
        int metasVendedor = 0;
        float promedio = 0.0f;
        float promedioVendedor = 0.0f;
        float promedioAnterior = 0.0f;
        float mayorPromedio = 0.0f;
        float menorPromedio = 5001.0f;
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
                    metas = 0;
                    noMetas = 0;
                    extremos = 0;
                    mayor = 100;
                    menor = 5001;
                    bajas = 0;
                    regulares = 0;
                    buenas = 0;
                    excelentes = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 5001;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de vendedores");
                    vendedores = sc.nextInt();
                    while (vendedores <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        vendedores = sc.nextInt();
                    }

                    for (int v = 1; v <= vendedores; v++) {
                        totalVendedor = 0;
                        mayorVendedor = 100;
                        menorVendedor = 5001;
                        metasVendedor = 0;
                        System.out.println("Vendedor " + v);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (dólares)");
                            venta = sc.nextFloat();
                            while (venta < 100 || venta > 5000) {
                                System.out.println("Dato inválido, debe estar entre 100 y 5000");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                venta = sc.nextFloat();
                            }
                            validos++;

                            if (venta < 500) {
                                System.out.println("Alerta: venta muy baja");
                            }

                            if (venta == 100 || venta == 5000) {
                                System.out.println("Valor extremo");
                                extremos++;
                            }

                            if (venta <= 1000) {
                                categoria = 1;
                            } else if (venta <= 2500) {
                                categoria = 2;
                            } else if (venta <= 4000) {
                                categoria = 3;
                            } else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Venta: Baja");
                                    bajas++;
                                    break;
                                case 2:
                                    System.out.println("Venta: Regular");
                                    regulares++;
                                    break;
                                case 3:
                                    System.out.println("Venta: Buena");
                                    buenas++;
                                    break;
                                case 4:
                                    excelentes++;
                                    if (venta > 4500) {
                                        System.out.println("Venta: Excelente - VENDEDOR ESTRELLA");
                                    } else {
                                        System.out.println("Venta: Excelente");
                                    }
                                    break;
                            }

                            if (venta >= 2500) {
                                System.out.println("Meta alcanzada");
                                metas++;
                                metasVendedor++;
                                if (v > 1 && venta > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
                            } else {
                                System.out.println("Meta no alcanzada");
                                noMetas++;
                            }

                            totalVendedor = totalVendedor + venta;
                            total = total + venta;

                            if (venta > mayorVendedor) {
                                mayorVendedor = venta;
                            }
                            if (venta < menorVendedor) {
                                menorVendedor = venta;
                            }
                            if (venta > mayor) {
                                mayor = venta;
                            }
                            if (venta < menor) {
                                menor = venta;
                            }
                        }

                        promedioVendedor = totalVendedor / 5f;
                        porcentaje = metasVendedor * 100f / 5;
                        System.out.println("Resultados del vendedor " + v);
                        System.out.println("Total: " + totalVendedor + " dólares");
                        System.out.println("Promedio: " + promedioVendedor + " dólares");
                        System.out.println("Mayor: " + mayorVendedor + " dólares");
                        System.out.println("Menor: " + menorVendedor + " dólares");
                        System.out.println("Metas alcanzadas: " + metasVendedor + " de 5 (" + porcentaje + " %)");

                        if (v > 1) {
                            if (promedioVendedor > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioVendedor < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioVendedor > mayorPromedio) {
                            mayorPromedio = promedioVendedor;
                            grupoMayor = v;
                        }
                        if (promedioVendedor < menorPromedio) {
                            menorPromedio = promedioVendedor;
                            grupoMenor = v;
                        }
                        promedioAnterior = promedioVendedor;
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
                System.out.println("Grupos procesados: " + vendedores);
                System.out.println("Total procesado: " + total + " dólares");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " dólares");
                    System.out.println("Mayor valor: " + mayor + " dólares");
                    System.out.println("Menor valor: " + menor + " dólares");
                    porcentaje = metas * 100f / validos;
                    System.out.println("Metas alcanzadas: " + metas);
                    System.out.println("Metas no alcanzadas: " + noMetas);
                    System.out.println("Cumplimiento de metas: " + porcentaje + " %");
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = bajas * 100f / validos;
                    System.out.println("Bajas: " + bajas + " (" + porcentaje + " %)");
                    porcentaje = regulares * 100f / validos;
                    System.out.println("Regulares: " + regulares + " (" + porcentaje + " %)");
                    porcentaje = buenas * 100f / validos;
                    System.out.println("Buenas: " + buenas + " (" + porcentaje + " %)");
                    porcentaje = excelentes * 100f / validos;
                    System.out.println("Excelentes: " + excelentes + " (" + porcentaje + " %)");
                    if (promedio <= 1000) {
                        System.out.println("Clasificación final: Baja");
                    } else if (promedio <= 2500) {
                        System.out.println("Clasificación final: Regular");
                    } else if (promedio <= 4000) {
                        System.out.println("Clasificación final: Buena");
                    } else {
                        System.out.println("Clasificación final: Excelente");
                    }
                    System.out.println("Grupo con mayor promedio: Vendedor " + grupoMayor + " (" + mayorPromedio + " dólares)");
                    System.out.println("Grupo con menor promedio: Vendedor " + grupoMenor + " (" + menorPromedio + " dólares)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " dólares");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}