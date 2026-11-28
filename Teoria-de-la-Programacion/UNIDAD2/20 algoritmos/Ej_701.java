import java.util.Scanner;

public class Ej_701 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int huespedes = 0;
        int noches = 0;
        int anterior = 0;
        int categoria = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        int mayor = 1;
        int menor = 31;
        int cortas = 0;
        int medias = 0;
        int largas = 0;
        int extendidas = 0;
        int totalHuesped = 0;
        int mayorHuesped = 1;
        int menorHuesped = 31;
        int repetidosHuesped = 0;
        int sobreMitadHuesped = 0;
        float promedio = 0;
        float promedioHuesped = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 31;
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
                    menor = 31;
                    cortas = 0;
                    medias = 0;
                    largas = 0;
                    extendidas = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 31;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de huéspedes");
                    huespedes = sc.nextInt();
                    while (huespedes <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        huespedes = sc.nextInt();
                    }

                    for (int h = 1; h <= huespedes; h++) {
                        totalHuesped = 0;
                        mayorHuesped = 1;
                        menorHuesped = 31;
                        repetidosHuesped = 0;
                        sobreMitadHuesped = 0;
                        anterior = 0;
                        System.out.println("Huésped " + h);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (noches)");
                            noches = sc.nextInt();
                            while (noches < 1 || noches > 30) {
                                System.out.println("Dato inválido, debe estar entre 1 y 30");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                noches = sc.nextInt();
                            }
                            validos++;

                            if (noches == anterior) {
                                System.out.println("Valor repetido");
                                repetidos++;
                                repetidosHuesped++;
                            }

                            if (noches == 1 || noches == 30) {
                                System.out.println("Valor extremo");
                                extremos++;
                            }

                            if (noches <= 3) {
                                categoria = 1;
                            } else if (noches <= 7) {
                                categoria = 2;
                            } else if (noches <= 15) {
                                categoria = 3;
                            } else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Estancia: Corta");
                                    cortas++;
                                    break;
                                case 2:
                                    System.out.println("Estancia: Media");
                                    medias++;
                                    break;
                                case 3:
                                    System.out.println("Estancia: Larga");
                                    largas++;
                                    break;
                                case 4:
                                    extendidas++;
                                    if (noches > 25) {
                                        System.out.println("Estancia: Extendida - ESTANCIA PROLONGADA");
                                    } else {
                                        System.out.println("Estancia: Extendida");
                                    }
                                    break;
                            }

                            if (noches >= 15) {
                                System.out.println("Aplica descuento");
                                sobreMitadHuesped++;
                                if (h > 1 && noches > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
                            } else {
                                System.out.println("Tarifa normal");
                            }

                            totalHuesped = totalHuesped + noches;
                            total = total + noches;

                            if (noches > mayorHuesped) {
                                mayorHuesped = noches;
                            }
                            if (noches < menorHuesped) {
                                menorHuesped = noches;
                            }
                            if (noches > mayor) {
                                mayor = noches;
                            }
                            if (noches < menor) {
                                menor = noches;
                            }

                            anterior = noches;
                        }

                        promedioHuesped = totalHuesped / 5f;
                        porcentaje = sobreMitadHuesped * 100f / 5;
                        System.out.println("Resultados del huésped " + h);
                        System.out.println("Total: " + totalHuesped + " noches");
                        System.out.println("Promedio: " + promedioHuesped + " noches");
                        System.out.println("Mayor: " + mayorHuesped + " noches");
                        System.out.println("Menor: " + menorHuesped + " noches");
                        System.out.println("Valores repetidos: " + repetidosHuesped);
                        System.out.println("Sobre la mitad: " + sobreMitadHuesped + " (" + porcentaje + " %)");

                        if (h > 1) {
                            if (promedioHuesped > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioHuesped < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioHuesped > mayorPromedio) {
                            mayorPromedio = promedioHuesped;
                            grupoMayor = h;
                        }
                        if (promedioHuesped < menorPromedio) {
                            menorPromedio = promedioHuesped;
                            grupoMenor = h;
                        }
                        promedioAnterior = promedioHuesped;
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
                System.out.println("Grupos procesados: " + huespedes);
                System.out.println("Total procesado: " + total + " noches");
                System.out.println("Registros válidos: " + validos);
                System.out.println("Registros rechazados: " + rechazados);
                if (validos > 0) {
                    promedio = total / (float) validos;
                    porcentaje = rechazados * 100f / (validos + rechazados);
                    System.out.println("Porcentaje de rechazados: " + porcentaje + " %");
                    System.out.println("Promedio: " + promedio + " noches");
                    System.out.println("Mayor valor: " + mayor + " noches");
                    System.out.println("Menor valor: " + menor + " noches");
                    System.out.println("Valores repetidos: " + repetidos);
                    System.out.println("Valores extremos: " + extremos);
                    porcentaje = cortas * 100f / validos;
                    System.out.println("Cortas: " + cortas + " (" + porcentaje + " %)");
                    porcentaje = medias * 100f / validos;
                    System.out.println("Medias: " + medias + " (" + porcentaje + " %)");
                    porcentaje = largas * 100f / validos;
                    System.out.println("Largas: " + largas + " (" + porcentaje + " %)");
                    porcentaje = extendidas * 100f / validos;
                    System.out.println("Extendidas: " + extendidas + " (" + porcentaje + " %)");
                    if (promedio <= 3) {
                        System.out.println("Clasificación final: Corta");
                    } else if (promedio <= 7) {
                        System.out.println("Clasificación final: Media");
                    } else if (promedio <= 15) {
                        System.out.println("Clasificación final: Larga");
                    } else {
                        System.out.println("Clasificación final: Extendida");
                    }
                    System.out.println("Grupo con mayor promedio: Huésped " + grupoMayor + " (" + mayorPromedio + " noches)");
                    System.out.println("Grupo con menor promedio: Huésped " + grupoMenor + " (" + menorPromedio + " noches)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " noches");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}