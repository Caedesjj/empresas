import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[][] empresas = new String[4][5];

        empresas[0][0] = "Textiles LiusP";
        empresas[0][1] = "Comidas rápidas: ¡Que Alitas!";
        empresas[0][2] = "Panaderia DKCH";
        empresas[0][3] = "Zapateria donde Mercedes";
        empresas[0][4] = "Supermercado San Juan";
        empresas[1][0] = "20/03/2008";
        empresas[1][1] = "25/12/2018";
        empresas[1][2] = "14/04/2015";
        empresas[1][3] = "17/03/2000";
        empresas[1][4] = "10/06/1999";
        empresas[2][0] = "37456000";
        empresas[2][1] = "62876000";
        empresas[2][2] = "123345000";
        empresas[2][3] = "12500000";
        empresas[2][4] = "92889000";
        empresas[3][0] = "342";
        empresas[3][1] = "2347";
        empresas[3][2] = "5654";
        empresas[3][3] = "398";
        empresas[3][4] = "2654";

        String[] tipoDato = {"Empresa:", "Fecha:", "Ventas:", "Clientes:"};
        String[] tiposOrdenamiento = {"NOMBRES", "FECHAS", "VENTAS", "CLIENTES"};
        String[][] opcionesOrden = {
                {"A-Z (Ascendente)", "Z-A (Descendente)"},
                {"Más antigua primero (Ascendente)", "Más reciente primero (Descendente)"},
                {"Menor a mayor (Ascendente)", "Mayor a menor (Descendente)"},
                {"Menor a mayor (Ascendente)", "Mayor a menor (Descendente)"}
        };
        String[][] mensajesResultado = {
                {"ORDENADO POR NOMBRES (A-Z):", "ORDENADO POR NOMBRES (Z-A):"},
                {"ORDENADO POR FECHAS (MÁS ANTIGUA PRIMERO):", "ORDENADO POR FECHAS (MÁS RECIENTE PRIMERO):"},
                {"ORDENADO POR VENTAS (MENOR A MAYOR):", "ORDENADO POR VENTAS (MAYOR A MENOR):"},
                {"ORDENADO POR CLIENTES (MENOR A MAYOR):", "ORDENADO POR CLIENTES (MAYOR A MENOR):"}
        };

        // Mostrar datos originales
        System.out.println("=== DATOS ORIGINALES ===");
        for (int col = 0; col < empresas[0].length; col++) {
            System.out.println("--- Empresa " + (col + 1) + " ---");
            for (int fila = 0; fila < empresas.length; fila++) {
                System.out.println(tipoDato[fila] + " " + empresas[fila][col]);
            }
            System.out.println();
        }

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("           MENÚ DE ORDENAMIENTO");
            System.out.println("=".repeat(50));
            for (int i = 0; i < tiposOrdenamiento.length; i++) {
                System.out.println((i + 1) + ". Ordenar por " + tiposOrdenamiento[i]);
            }
            System.out.println("0. Salir");
            System.out.println("=".repeat(50));
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();

                if (opcion == 0) {
                    System.out.println("Gracias por usar el sistema!");
                    continuar = false;
                } else if (opcion >= 1 && opcion <= 4) {
                    int tipoOrden = opcion - 1;

                    System.out.println("\n--- ORDENAR POR " + tiposOrdenamiento[tipoOrden] + " ---");
                    System.out.println("1. " + opcionesOrden[tipoOrden][0]);
                    System.out.println("2. " + opcionesOrden[tipoOrden][1]);
                    System.out.print("Seleccione el orden: ");

                    try {
                        int orden = scanner.nextInt();

                        if (orden == 1 || orden == 2) {
                            // Crear copia del array
                            String[][] copia = new String[empresas.length][empresas[0].length];
                            for (int i = 0; i < empresas.length; i++) {
                                for (int j = 0; j < empresas[i].length; j++) {
                                    copia[i][j] = empresas[i][j];
                                }
                            }

                            // Algoritmo burbuja unificado
                            int n = copia[0].length;
                            boolean ascendente = (orden == 1);

                            for (int i = 0; i < n - 1; i++) {
                                for (int j = 0; j < n - i - 1; j++) {
                                    boolean intercambiar = false;

                                    switch (tipoOrden) {
                                        case 0: // Nombres
                                            if (ascendente) {
                                                intercambiar = copia[0][j].compareToIgnoreCase(copia[0][j + 1]) > 0;
                                            } else {
                                                intercambiar = copia[0][j].compareToIgnoreCase(copia[0][j + 1]) < 0;
                                            }
                                            break;

                                        case 1: // Fechas
                                            try {
                                                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                                                Date fecha1 = formato.parse(copia[1][j]);
                                                Date fecha2 = formato.parse(copia[1][j + 1]);

                                                if (ascendente) {
                                                    intercambiar = fecha1.after(fecha2);
                                                } else {
                                                    intercambiar = fecha1.before(fecha2);
                                                }
                                            } catch (ParseException e) {
                                                System.err.println("Error al parsear fecha: " + e.getMessage());
                                            }
                                            break;

                                        case 2: // Ventas
                                            long ventas1 = Long.parseLong(copia[2][j]);
                                            long ventas2 = Long.parseLong(copia[2][j + 1]);

                                            if (ascendente) {
                                                intercambiar = ventas1 > ventas2;
                                            } else {
                                                intercambiar = ventas1 < ventas2;
                                            }
                                            break;

                                        case 3: // Clientes
                                            int clientes1 = Integer.parseInt(copia[3][j]);
                                            int clientes2 = Integer.parseInt(copia[3][j + 1]);

                                            if (ascendente) {
                                                intercambiar = clientes1 > clientes2;
                                            } else {
                                                intercambiar = clientes1 < clientes2;
                                            }
                                            break;
                                    }

                                    if (intercambiar) {
                                        // Intercambiar columnas completas
                                        for (int fila = 0; fila < copia.length; fila++) {
                                            String temp = copia[fila][j];
                                            copia[fila][j] = copia[fila][j + 1];
                                            copia[fila][j + 1] = temp;
                                        }
                                    }
                                }
                            }

                            // Mostrar resultado
                            System.out.println("\n" + mensajesResultado[tipoOrden][orden - 1]);
                            for (int col = 0; col < copia[0].length; col++) {
                                System.out.println("--- Empresa " + (col + 1) + " ---");
                                for (int fila = 0; fila < copia.length; fila++) {
                                    System.out.println(tipoDato[fila] + " " + copia[fila][col]);
                                }
                                System.out.println();
                            }
                        } else {
                            System.out.println("Opción inválida.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error: Ingrese solo números.");
                        scanner.nextLine();
                    }
                } else {
                    System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese solo números.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}