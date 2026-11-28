import java.util.Scanner;

public class Ej_707 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int procesado = 0;
        int vendedores = 0;
        float venta = 0;
        int categoria = 0;
        float total = 0;
        int validos = 0;
        int rechazados = 0;
        int metas = 0;
        int noMetas = 0;
        int extremos = 0;
        float mayor = 100;
        float menor = 5001;
        int bajas = 0;
        int regulares = 0;
        int buenas = 0;
        int excelentes = 0;
        float totalVendedor = 0;
        float mayorVendedor = 100;
        float menorVendedor = 5001;
        int metasVendedor = 0;
        float promedio = 0;
        float promedioVendedor = 0;
        float promedioAnterior = 0;
        float mayorPromedio = 0;
        float menorPromedio = 5001;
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