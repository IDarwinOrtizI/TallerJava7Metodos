package Ecommerce;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables de entrada
        double peso = 0;
        int distancia = 0;
        String tipoEnvio;

        // Variables de control y resultado
        boolean pesoValido;
        double recargoTipo = 0;

        System.out.println("--- INICIO MÓDULO DE CÁLCULO DE ENVÍOS ---");

        // --- 1. Pedir y validar Peso (con do-while) ---
        do {
            System.out.println("\n Digite el peso del producto (en kg, máx. 50 kg): ");

            peso = scanner.nextDouble();
            scanner.nextLine();

            pesoValido = CalculadoraEnvios.validarPeso(peso);

            if (!pesoValido) {
                System.out.println("ERROR: El peso debe ser mayor a 0 y menor o igual a 50 kg. Intente de nuevo.");
            }
        } while (!pesoValido);

        // --- 2. Pedir distancia ---
        System.out.println("\nDigite la distancia de entrga (en km): ");
        distancia = scanner.nextInt();
        scanner.nextLine();

        // --- 3. Validar tipo de envio ---
        boolean tipoValido;
        do {
            System.out.println("\nDigite el tipo de envio ('normal', 'express', 'prioritario' ): ");
            tipoEnvio = scanner.nextLine();

            recargoTipo = CalculadoraEnvios.calcularRecargoTipo(tipoEnvio);

            if (recargoTipo == -1.00){
                System.out.println("Error: Tipo de envio invalido. Opciones: 'normal', 'express', 'prioritario'.");
                tipoValido = false;
            }else{
                tipoValido = true;
            }
        }while (!tipoValido);

        // --- 4. Llamar a generarResumen ---
        double tarifaBase = CalculadoraEnvios.calcularTarifaBase(peso);
        double recargoDistancia = CalculadoraEnvios.calcularRecargoDistancia(distancia);

        String resumenFinal = CalculadoraEnvios.generarResumen(tarifaBase, recargoDistancia, recargoTipo);

        // --- 5. Imprimir el resumen final ---
        System.out.println(resumenFinal);

        scanner.close();
    }
}
