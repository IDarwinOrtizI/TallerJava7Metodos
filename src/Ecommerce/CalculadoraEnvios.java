package Ecommerce;

import java.util.Scanner;

public class CalculadoraEnvios {
    Scanner scanner = new Scanner(System.in);

    public static boolean validarPeso(double peso){
        return peso > 0 && peso <= 50;
    }

    public static double calcularTarifaBase(double peso){
        if (peso <= 1){
            return 5.00;
        } else if (peso <= 5) {
            return 10.00;
        } else if (peso <= 20) {
            return 20.00;
        }else {
            return 50.00;
        }
    }

    public static double calcularRecargoDistancia(int km){
        if (km <10){
            return 0.00;
        } else if (km <= 50) {
            return 5.00;
        } else if (km <= 200) {
            return 15.00;
        }else {
            return 30.00;
        }
    }

    public static double calcularRecargoTipo(String tipo){
        switch (tipo.toLowerCase()){
            case "normal":
                return 0.00;
            case "express":
                return 15.00;
            case "prioritario":
                return 30.00;
            default:
                System.out.println("Error, tipo invalido");
                return -1.00;
        }
    }

    public static String generarResumen(double tarifaBase, double recargoDistancia, double recargoTipo){
        double totalFinal = tarifaBase + recargoDistancia + recargoTipo;

        String separador = "";

        return "\nTarifa Base (por peso): USD $" + tarifaBase +
                "\nRecargo por Distancia: USD $" + recargoDistancia +
                "\nRecargo por Tipo: USD $" + recargoTipo +
                "\nTOTAL FINAL DE ENVÍO: USD $" + totalFinal;
    }
}
