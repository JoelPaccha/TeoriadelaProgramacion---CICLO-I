import java.util.Scanner;

public class Ej_700 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int participantes = 0;
        int puntuacion = 0;
        int anterior = -1;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 0;
        int menor = 501;
        int deficientes = 0;
        int regulares = 0;
        int buenos = 0;
        int excelentes = 0;
        int totalParticipante = 0;
        int mayorParticipante = 0;
        int menorParticipante = 501;
        int repetidosParticipante = 0;
        int sobreMitadParticipante = 0;
        float promedio = 0;
        float promedioParticipante = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 501;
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
                    repetidos = 0;
                    extremos = 0;
                    mayor = 0;
                    menor = 501;
                    deficientes = 0;
                    regulares = 0;
                    buenos = 0;
                    excelentes = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 501;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de participantes");
                    participantes = sc.nextInt();
                    while (participantes <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        participantes = sc.nextInt();
                    }

                    for (int p = 1; p <= participantes; p++) {
                        totalParticipante = 0;
                        mayorParticipante = 0;
                        menorParticipante = 501;
                        repetidosParticipante = 0;
                        sobreMitadParticipante = 0;
                        anterior = -1;
                        System.out.println("Participante " + p);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (puntos)");
                            puntuacion = sc.nextInt();
                            while (puntuacion < 0 || puntuacion > 500) {
                                System.out.println("Dato inválido, debe estar entre 0 y 500");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                puntuacion = sc.nextInt();
                            }
                            validos++;

                            if (puntuacion == anterior) {
                                System.out.println("Valor repetido");
                                repetidos++;
                                repetidosParticipante++;
                            }

                            if (puntuacion == 0 || puntuacion == 500) {
                                System.out.println("Valor extremo");
                                extremos++;
                            }

                            if (puntuacion <= 125) {
                                categoria = 1;
                            } else if (puntuacion <= 250) {
                                categoria = 2;
                            } else if (puntuacion <= 375) {
                                categoria = 3;
                            } else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Desempeño: Deficiente");
                                    deficientes++;
                                    break;
                                case 2:
                                    System.out.println("Desempeño: Regular");
                                    regulares++;
                                    break;
                                case 3:
                                    System.out.println("Desempeño: Bueno");
                                    buenos++;
                                    break;
                                case 4:
                                    excelentes++;
                                    if (puntuacion > 450) {
                                        System.out.println("Desempeño: Excelente - DESTACADO");
                                    } else {
                                        System.out.println("Desempeño: Excelente");
                                    }
                                    break;
                            }

                            if (puntuacion >= 250) {
                                System.out.println("Supera la media del torneo");
                                sobreMitadParticipante++;
                                if (p > 1 && puntuacion > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
                            } else {
                                System.out.println("Por debajo de la media del torneo");
                            }

                            totalParticipante = totalParticipante + puntuacion;
                            total = total + puntuacion;

                            if (puntuacion > mayorParticipante) {
                                mayorParticipante = puntuacion;
                            }
                            if (puntuacion < menorParticipante) {
                                menorParticipante = puntuacion;
                            }
                            if (puntuacion > mayor) {
                                mayor = puntuacion;
                            }
                            if (puntuacion < menor) {
                                menor = puntuacion;
                            }

                            anterior = puntuacion;
                        }

                        promedioParticipante = totalParticipante / 5f;
                        porcentaje = sobreMitadParticipante * 100f / 5;
                        System.out.println("Resultados del participante " + p);
                        System.out.println("Total: " + totalParticipante + " puntos");
                        System.out.println("Promedio: " + promedioParticipante + " puntos");
                        System.out.println("Mayor: " + mayorParticipante + " puntos");
                        System.out.println("Menor: " + menorParticipante + " puntos");
                        System.out.println("Valores repetidos: " + repetidosParticipante);
                        System.out.println("Sobre la mitad: " + sobreMitadParticipante + " (" + porcentaje + " %)");

                        if (p > 1) {
                            if (promedioParticipante > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioParticipante < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioParticipante > mayorPromedio) {
                            mayorPromedio = promedioParticipante;
                            grupoMayor = p;
                        }
                        if (promedioParticipante < menorPromedio) {
                            menorPromedio = promedioParticipante;
                            grupoMenor = p;
                        }
                        promedioAnterior = promedioParticipante;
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
                System.out.println("Grupos procesados: " + participantes);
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
                    porcentaje = deficientes * 100f / validos;
                    System.out.println("Deficientes: " + deficientes + " (" + porcentaje + " %)");
                    porcentaje = regulares * 100f / validos;
                    System.out.println("Regulares: " + regulares + " (" + porcentaje + " %)");
                    porcentaje = buenos * 100f / validos;
                    System.out.println("Buenos: " + buenos + " (" + porcentaje + " %)");
                    porcentaje = excelentes * 100f / validos;
                    System.out.println("Excelentes: " + excelentes + " (" + porcentaje + " %)");
                    if (promedio <= 125) {
                        System.out.println("Clasificación final: Deficiente");
                    } else if (promedio <= 250) {
                        System.out.println("Clasificación final: Regular");
                    } else if (promedio <= 375) {
                        System.out.println("Clasificación final: Bueno");
                    } else {
                        System.out.println("Clasificación final: Excelente");
                    }
                    System.out.println("Grupo con mayor promedio: Participante " + grupoMayor + " (" + mayorPromedio + " puntos)");
                    System.out.println("Grupo con menor promedio: Participante " + grupoMenor + " (" + menorPromedio + " puntos)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " puntos");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}