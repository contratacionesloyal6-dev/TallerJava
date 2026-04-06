package com.mycompany.mavenproject1;

import java.util.Scanner;

public class SimuladorMatricula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Entrada de Datos Personales ---
        System.out.println("--- REGISTRO DE MATRÍCULA ---");
        System.out.print("Nombres: ");
        String nombres = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Documento: ");
        String documento = sc.nextLine();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        // --- Menú de Carreras ---
        System.out.println("\nSeleccione la Carrera:");
        System.out.println("1. Ingeniería de Sistemas");
        System.out.println("2. Administración de Empresas");
        System.out.println("3. Psicología");
        System.out.print("Opción: ");
        int opcionCarrera = sc.nextInt();
        
        String carrera = switch (opcionCarrera) {
            case 1 -> "Ingeniería de Sistemas";
            case 2 -> "Administración de Empresas";
            case 3 -> "Psicología";
            default -> "No especificada";
        };

        System.out.print("Ingrese el semestre actual: ");
        int semestre = sc.nextInt();

        // --- Lógica de Costos ---
        double costoBase = 1500;
        double totalPagar = 0;
        double recargoSemestre = 0;
        double costoMateriasAplazadas = 0;

        System.out.print("¿Es curso en línea (sin materias aplazadas)? (1: Sí / 2: No): ");
        int esEnLinea = sc.nextInt();

        if (esEnLinea == 1) {
            // Caso: En línea (Sin aplazadas)
            if (semestre >= 5) {
                recargoSemestre = costoBase * 0.05;
            }
            totalPagar = costoBase + recargoSemestre;
        } else {
            // Caso: Con materias aplazadas
            System.out.print("Ingrese el número total de créditos de las materias aplazadas: ");
            int creditos = sc.nextInt();
            
            double valorCredito;
            if (semestre >= 1 && semestre <= 3) {
                valorCredito = 20;
            } else if (semestre >= 4 && semestre <= 6) {
                valorCredito = 25;
            } else {
                valorCredito = 30;
            }
            
            costoMateriasAplazadas = creditos * valorCredito;
            totalPagar = costoBase + costoMateriasAplazadas;
        }

        // --- Impresión del Recibo ---
        System.out.println("\n========================================");
        System.out.println("          RECIBO DE INSCRIPCIÓN         ");
        System.out.println("========================================");
        System.out.println("ESTUDIANTE: " + nombres + " " + apellidos);
        System.out.println("DOCUMENTO:  " + documento);
        System.out.println("DIRECCIÓN:  " + direccion);
        System.out.println("TELÉFONO:   " + telefono);
        System.out.println("CARRERA:    " + carrera);
        System.out.println("SEMESTRE:   " + semestre);
        System.out.println("----------------------------------------");
        
        if (esEnLinea == 1) {
            System.out.println("MODALIDAD: En línea (Regular)");
            System.out.println("Matrícula Base: $1500");
            if (recargoSemestre > 0) {
                System.out.println("Recargo 5% (>= 5to sem): $" + recargoSemestre);
            }
        } else {
            System.out.println("MODALIDAD: Presencial / Con Aplazadas");
            System.out.println("Matrícula Base: $1500");
            System.out.println("Costo Materias Aplazadas: $" + costoMateriasAplazadas);
        }
        
        System.out.println("----------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + totalPagar);
        System.out.println("========================================");
        
        sc.close();
    }
}    

