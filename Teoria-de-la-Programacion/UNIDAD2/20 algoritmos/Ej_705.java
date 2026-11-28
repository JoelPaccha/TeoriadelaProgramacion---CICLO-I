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
        float promedio = 0;
        float promedioRepartidor = 0;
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