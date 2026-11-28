import java.util.Scanner;

public class Ej_704 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int participantes = 0;
        int nivel = 0;
        int anterior = -1;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 0;
        int menor = 101;
        int iniciales = 0;
        int basicos = 0;
        int intermedios = 0;
        int avanzados = 0;
        int totalParticipante = 0;
        int mayorParticipante = 0;
        int menorParticipante = 101;
        int repetidosParticipante = 0;
        int sobreMitadParticipante = 0;
        float promedio = 0;
        float promedioParticipante = 0;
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
                    repetidos = 0;
                    extremos = 0;
                    mayor = 0;
                    menor = 101;
                    iniciales = 0;
                    basicos = 0;
                    intermedios = 0;
                    avanzados = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 101;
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
                        menorParticipante = 101;
                        repetidosParticipante = 0;
                        sobreMitadParticipante = 0;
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
                                repetidosParticipante++;
                            }

                            if (nivel == 0 || nivel == 100) {
                                System.out.println("Valor extremo");
                                extremos++;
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
                                sobreMitadParticipante++;
                                if (p > 1 && nivel > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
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
                    porcentaje = iniciales * 100f / validos;
                    System.out.println("Iniciales: " + iniciales + " (" + porcentaje + " %)");
                    porcentaje = basicos * 100f / validos;
                    System.out.println("Básicos: " + basicos + " (" + porcentaje + " %)");
                    porcentaje = intermedios * 100f / validos;
                    System.out.println("Intermedios: " + intermedios + " (" + porcentaje + " %)");
                    porcentaje = avanzados * 100f / validos;
                    System.out.println("Avanzados: " + avanzados + " (" + porcentaje + " %)");
                    if (promedio <= 25) {
                        System.out.println("Clasificación final: Inicial");
                    } else if (promedio <= 50) {
                        System.out.println("Clasificación final: Básico");
                    } else if (promedio <= 75) {
                        System.out.println("Clasificación final: Intermedio");
                    } else {
                        System.out.println("Clasificación final: Avanzado");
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