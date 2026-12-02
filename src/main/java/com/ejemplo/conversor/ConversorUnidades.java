package com.ejemplo.conversor;

import java.util.Scanner;

/**
 * Programa CLI para convertir unidades básicas (Ejercicio 2).
 */
public class ConversorUnidades {

    private static final double FACTOR_KM_A_MILLAS = 0.621371;
    private static final double FACTOR_KG_A_LIBRAS = 2.20462;
    private static final double CM_POR_PULGADA = 2.54;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            Integer opcion = leerEntero(scanner, "Selecciona una opción (0-4): ");
            if (opcion == null) {
                System.out.println("Entrada no válida. Ingresa un número entero.\n");
                continue;
            }
            continuar = ejecutarOpcion(scanner, opcion);
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("=== Conversor de Unidades ===");
        System.out.println("1) Kilómetros a Millas");
        System.out.println("2) Celsius a Fahrenheit");
        System.out.println("3) Kilogramos a Libras");
        System.out.println("4) Centímetros a Pulgadas");
        System.out.println("0) Salir");
    }

    private static boolean ejecutarOpcion(Scanner scanner, int opcion) {
        switch (opcion) {
            case 1:
                Double km = leerNumeroNoNegativo(scanner, "Ingresa los kilómetros: ");
                if (km != null) {
                    System.out.printf("%.2f km = %.4f millas%n%n", km, kilometrosAMillas(km));
                }
                return true;
            case 2:
                Double celsius = leerNumero(scanner, "Ingresa los grados Celsius: ");
                if (celsius != null) {
                    System.out.printf("%.2f °C = %.2f °F%n%n", celsius, celsiusAFahrenheit(celsius));
                }
                return true;
            case 3:
                Double kg = leerNumeroNoNegativo(scanner, "Ingresa los kilogramos: ");
                if (kg != null) {
                    System.out.printf("%.2f kg = %.4f libras%n%n", kg, kilogramosALibras(kg));
                }
                return true;
            case 4:
                Double cm = leerNumeroNoNegativo(scanner, "Ingresa los centímetros: ");
                if (cm != null) {
                    System.out.printf("%.2f cm = %.4f pulgadas%n%n", cm, centimetrosAPulgadas(cm));
                }
                return true;
            case 0:
                System.out.println("¡Hasta luego!");
                return false;
            default:
                System.out.println("Opción no válida. Elige entre 0 y 4.\n");
                return true;
        }
    }

    private static Integer leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String texto = scanner.nextLine().trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Double leerNumero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String texto = scanner.nextLine().trim().replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida. Debes ingresar un número.\n");
            return null;
        }
    }

    private static Double leerNumeroNoNegativo(Scanner scanner, String mensaje) {
        Double valor = leerNumero(scanner, mensaje);
        if (valor != null && valor < 0) {
            System.out.println("El valor no puede ser negativo.\n");
            return null;
        }
        return valor;
    }

    /** Convierte kilómetros a millas. */
    public static double kilometrosAMillas(double km) {
        return km * FACTOR_KM_A_MILLAS;
    }

    /** Convierte grados Celsius a grados Fahrenheit. */
    public static double celsiusAFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    /** Convierte kilogramos a libras. */
    public static double kilogramosALibras(double kg) {
        return kg * FACTOR_KG_A_LIBRAS;
    }

    /** Convierte centímetros a pulgadas. */
    public static double centimetrosAPulgadas(double cm) {
        return cm / CM_POR_PULGADA;
    }
}
