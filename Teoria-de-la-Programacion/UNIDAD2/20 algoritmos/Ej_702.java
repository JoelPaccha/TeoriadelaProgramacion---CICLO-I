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
        float promedio = 0;
        float promedioTrabajador = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 241;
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