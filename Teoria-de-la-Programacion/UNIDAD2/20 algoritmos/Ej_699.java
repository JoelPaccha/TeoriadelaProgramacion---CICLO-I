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
        float promedio = 0;
        float promedioPaciente = 0;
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