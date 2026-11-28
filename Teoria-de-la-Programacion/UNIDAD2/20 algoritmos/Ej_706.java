import java.util.Scanner;

public class Ej_706 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int estudiantes = 0;
        float calificacion = 0;
        int categoria = 0;
        float total = 0;
        int validos = 0;
        int rechazados = 0;
        int metas = 0;
        int noMetas = 0;
        int extremos = 0;
        float mayor = 0;
        float menor = 101;
        int insuficientes = 0;
        int regulares = 0;
        int buenos = 0;
        int excelentes = 0;
        float totalEstudiante = 0;
        float mayorEstudiante = 0;
        float menorEstudiante = 101;
        int metasEstudiante = 0;
        float promedio = 0;
        float promedioEstudiante = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 101;
        int grupoMayor = 0;
        int grupoMenor = 0;
        float porcentaje = 0;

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
                    mayor = 0;
                    menor = 101;
                    insuficientes = 0;
                    regulares = 0;
                    buenos = 0;
                    excelentes = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 101;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de estudiantes");
                    estudiantes = sc.nextInt();
                    while (estudiantes <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        estudiantes = sc.nextInt();
                    }

                    for (int e = 1; e <= estudiantes; e++) {
                        totalEstudiante = 0;
                        mayorEstudiante = 0;
                        menorEstudiante = 101;
                        metasEstudiante = 0;
                        System.out.println("Estudiante " + e);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (puntos)");
                            calificacion = sc.nextFloat();
                            while (calificacion < 0 || calificacion > 100) {
                                System.out.println("Dato inválido, debe estar entre 0 y 100");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                calificacion = sc.nextFloat();
                            }
                            validos++;

                            if (calificacion < 40) {
                                System.out.println("Alerta: rendimiento crítico");
                            }

                            if (calificacion == 0 || calificacion == 100) {
                                System.out.println("Valor extremo");
                                extremos++;
                            }

                            if (calificacion <= 50) {
                                categoria = 1;
                            } else if (calificacion <= 70) {
                                categoria = 2;
                            } else if (calificacion <= 85) {
                                categoria = 3;
                            } else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Rendimiento: Insuficiente");
                                    insuficientes++;
                                    break;
                                case 2:
                                    System.out.println("Rendimiento: Regular");
                                    regulares++;
                                    break;
                                case 3:
                                    System.out.println("Rendimiento: Bueno");
                                    buenos++;
                                    break;
                                case 4:
                                    excelentes++;
                                    if (calificacion > 95) {
                                        System.out.println("Rendimiento: Excelente - SOBRESALIENTE");
                                    } else {
                                        System.out.println("Rendimiento: Excelente");
                                    }
                                    break;
                            }

                            if (calificacion >= 70) {
                                System.out.println("Meta alcanzada");
                                metas++;
                                metasEstudiante++;
                                if (e > 1 && calificacion > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
                            } else {
                                System.out.println("Meta no alcanzada");
                                noMetas++;
                            }

                            totalEstudiante = totalEstudiante + calificacion;
                            total = total + calificacion;

                            if (calificacion > mayorEstudiante) {
                                mayorEstudiante = calificacion;
                            }
                            if (calificacion < menorEstudiante) {
                                menorEstudiante = calificacion;
                            }
                            if (calificacion > mayor) {
                                mayor = calificacion;
                            }
                            if (calificacion < menor) {
                                menor = calificacion;
                            }
                        }

                        promedioEstudiante = totalEstudiante / 5f;
                        porcentaje = metasEstudiante * 100f / 5;
                        System.out.println("Resultados del estudiante " + e);
                        System.out.println("Total: " + totalEstudiante + " puntos");
                        System.out.println("Promedio: " + promedioEstudiante + " puntos");
                        System.out.println("Mayor: " + mayorEstudiante + " puntos");
                        System.out.println("Menor: " + menorEstudiante + " puntos");
                        System.out.println("Metas alcanzadas: " + metasEstudiante + " de 5 (" + porcentaje + " %)");

                        if (e > 1) {
                            if (promedioEstudiante > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioEstudiante < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioEstudiante > mayorPromedio) {
                            mayorPromedio = promedioEstudiante;
                            grupoMayor = e;
                        }
                        if (promedioEstudiante < menorPromedio) {
                            menorPromedio = promedioEstudiante;
                            grupoMenor = e;
                        }
                        promedioAnterior = promedioEstudiante;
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
                System.out.println("Grupos procesados: " + estudiantes);
                System.out.println("Total procesado: " + total + " puntos");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " puntos");
                    System.out.println("Mayor valor: " + mayor + " puntos");
                    System.out.println("Menor valor: " + menor + " puntos");
                    porcentaje = metas * 100f / validos;
                    System.out.println("Metas alcanzadas: " + metas);
                    System.out.println("Metas no alcanzadas: " + noMetas);
                    System.out.println("Cumplimiento de metas: " + porcentaje + " %");
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = insuficientes * 100f / validos;
                    System.out.println("Insuficientes: " + insuficientes + " (" + porcentaje + " %)");
                    porcentaje = regulares * 100f / validos;
                    System.out.println("Regulares: " + regulares + " (" + porcentaje + " %)");
                    porcentaje = buenos * 100f / validos;
                    System.out.println("Buenos: " + buenos + " (" + porcentaje + " %)");
                    porcentaje = excelentes * 100f / validos;
                    System.out.println("Excelentes: " + excelentes + " (" + porcentaje + " %)");
                    if (promedio <= 50) {
                        System.out.println("Clasificación final: Insuficiente");
                    } else if (promedio <= 70) {
                        System.out.println("Clasificación final: Regular");
                    } else if (promedio <= 85) {
                        System.out.println("Clasificación final: Bueno");
                    } else {
                        System.out.println("Clasificación final: Excelente");
                    }
                    System.out.println("Grupo con mayor promedio: Estudiante " + grupoMayor + " (" + mayorPromedio + " puntos)");
                    System.out.println("Grupo con menor promedio: Estudiante " + grupoMenor + " (" + menorPromedio + " puntos)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " puntos");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}