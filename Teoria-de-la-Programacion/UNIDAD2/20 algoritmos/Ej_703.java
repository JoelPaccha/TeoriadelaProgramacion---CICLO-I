import java.util.Scanner;

public class Ej_703 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int facturas = 0;
        float importe = 0;
        float anterior = 0;
        int categoria = 0;
        float total = 0;
        int validos = 0;
        int rechazados = 0;
        int repetidos = 0;
        int extremos = 0;
        float mayor = 1;
        float menor = 10001;
        int pequenos = 0;
        int medianos = 0;
        int grandes = 0;
        int muyGrandes = 0;
        float totalFactura = 0;
        float mayorFactura = 1;
        float menorFactura = 10001;
        int repetidosFactura = 0;
        int sobreMitadFactura = 0;
        float iva = 0;
        float ivaFactura = 0;
        float ivaTotal = 0;
        float promedio = 0;
        float promedioFactura = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 10001;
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
                    menor = 10001;
                    pequenos = 0;
                    medianos = 0;
                    grandes = 0;
                    muyGrandes = 0;
                    ivaTotal = 0;
                    promedioAnterior = 0;
                    mayorPromedio = 0;
                    menorPromedio = 10001;
                    grupoMayor = 0;
                    grupoMenor = 0;

                    System.out.println("Ingrese el número de facturas");
                    facturas = sc.nextInt();
                    while (facturas <= 0) {
                        System.out.println("Número inválido, ingrese de nuevo");
                        facturas = sc.nextInt();
                    }

                    for (int f = 1; f <= facturas; f++) {
                        totalFactura = 0;
                        mayorFactura = 1;
                        menorFactura = 10001;
                        repetidosFactura = 0;
                        sobreMitadFactura = 0;
                        ivaFactura = 0;
                        anterior = 0;
                        System.out.println("Factura " + f);

                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Ingrese registro " + i + " (dólares)");
                            importe = sc.nextFloat();
                            while (importe < 1 || importe > 10000) {
                                System.out.println("Dato inválido, debe estar entre 1 y 10000");
                                rechazados++;
                                System.out.println("Ingrese registro " + i + " nuevamente");
                                importe = sc.nextFloat();
                            }
                            validos++;

                            if (importe == anterior) {
                                System.out.println("Valor repetido");
                                repetidos++;
                                repetidosFactura++;
                            }

                            if (importe == 1 || importe == 10000) {
                                System.out.println("Valor extremo");
                                extremos++;
                            }

                            if (importe <= 2500) {
                                categoria = 1;
                            } else if (importe <= 5000) {
                                categoria = 2;
                            } else if (importe <= 7500) {
                                categoria = 3;
                            } else {
                                categoria = 4;
                            }

                            switch (categoria) {
                                case 1:
                                    System.out.println("Importe: Pequeño");
                                    pequenos++;
                                    break;
                                case 2:
                                    System.out.println("Importe: Mediano");
                                    medianos++;
                                    break;
                                case 3:
                                    System.out.println("Importe: Grande");
                                    grandes++;
                                    break;
                                case 4:
                                    muyGrandes++;
                                    if (importe > 9000) {
                                        System.out.println("Importe: Muy grande - REQUIERE AUTORIZACIÓN");
                                    } else {
                                        System.out.println("Importe: Muy grande");
                                    }
                                    break;
                            }

                            if (importe >= 5000) {
                                System.out.println("Importe alto");
                                sobreMitadFactura++;
                                if (f > 1 && importe > promedioAnterior) {
                                    System.out.println("Supera el promedio del grupo anterior");
                                }
                            } else {
                                System.out.println("Importe bajo");
                            }

                            iva = importe * 0.15f;
                            System.out.println("IVA 15%: " + iva + " dólares");
                            ivaFactura = ivaFactura + iva;
                            ivaTotal = ivaTotal + iva;

                            totalFactura = totalFactura + importe;
                            total = total + importe;

                            if (importe > mayorFactura) {
                                mayorFactura = importe;
                            }
                            if (importe < menorFactura) {
                                menorFactura = importe;
                            }
                            if (importe > mayor) {
                                mayor = importe;
                            }
                            if (importe < menor) {
                                menor = importe;
                            }

                            anterior = importe;
                        }

                        promedioFactura = totalFactura / 5f;
                        porcentaje = sobreMitadFactura * 100f / 5;
                        System.out.println("Resultados de la factura " + f);
                        System.out.println("Total: " + totalFactura + " dólares");
                        System.out.println("Promedio: " + promedioFactura + " dólares");
                        System.out.println("Mayor: " + mayorFactura + " dólares");
                        System.out.println("Menor: " + menorFactura + " dólares");
                        System.out.println("Valores repetidos: " + repetidosFactura);
                        System.out.println("Sobre la mitad: " + sobreMitadFactura + " (" + porcentaje + " %)");
                        System.out.println("IVA de la factura: " + ivaFactura + " dólares");
                        System.out.println("Total con IVA: " + (totalFactura + ivaFactura) + " dólares");

                        if (f > 1) {
                            if (promedioFactura > promedioAnterior) {
                                System.out.println("Promedio mayor que el grupo anterior");
                            } else if (promedioFactura < promedioAnterior) {
                                System.out.println("Promedio menor que el grupo anterior");
                            } else {
                                System.out.println("Promedio igual al grupo anterior");
                            }
                        }
                        if (promedioFactura > mayorPromedio) {
                            mayorPromedio = promedioFactura;
                            grupoMayor = f;
                        }
                        if (promedioFactura < menorPromedio) {
                            menorPromedio = promedioFactura;
                            grupoMenor = f;
                        }
                        promedioAnterior = promedioFactura;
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
                System.out.println("Grupos procesados: " + facturas);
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
                    System.out.println("Valores repetidos: " + repetidos);
                    System.out.println("Valores extremos: " + extremos);
                    System.out.println("IVA total: " + ivaTotal + " dólares");
                    System.out.println("Total general con IVA: " + (total + ivaTotal) + " dólares");
                    porcentaje = pequenos * 100f / validos;
                    System.out.println("Pequeños: " + pequenos + " (" + porcentaje + " %)");
                    porcentaje = medianos * 100f / validos;
                    System.out.println("Medianos: " + medianos + " (" + porcentaje + " %)");
                    porcentaje = grandes * 100f / validos;
                    System.out.println("Grandes: " + grandes + " (" + porcentaje + " %)");
                    porcentaje = muyGrandes * 100f / validos;
                    System.out.println("Muy grandes: " + muyGrandes + " (" + porcentaje + " %)");
                    if (promedio <= 2500) {
                        System.out.println("Clasificación final: Pequeño");
                    } else if (promedio <= 5000) {
                        System.out.println("Clasificación final: Mediano");
                    } else if (promedio <= 7500) {
                        System.out.println("Clasificación final: Grande");
                    } else {
                        System.out.println("Clasificación final: Muy grande");
                    }
                    System.out.println("Grupo con mayor promedio: Factura " + grupoMayor + " (" + mayorPromedio + " dólares)");
                    System.out.println("Grupo con menor promedio: Factura " + grupoMenor + " (" + menorPromedio + " dólares)");
                    System.out.println("Diferencia entre grupos: " + (mayorPromedio - menorPromedio) + " dólares");
                } else {
                    System.out.println("No hay registros válidos para calcular resultados");
                }
            }
        } while (opcion != 3);

        sc.close();
    }
}