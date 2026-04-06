package com.mycompany.mavenproject1;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

public class GestionPuerto {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("--- SISTEMA DE ALQUILER DE AMARRES ---");

        // Datos del Cliente
        System.out.print("Nombre del Cliente: ");
        String nombreCliente = sc.nextLine();
        System.out.print("Cantidad de clientes asociados a este alquiler: ");
        int cantClientes = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        // Datos del Barco
        System.out.println("\n--- DATOS DEL BARCO ---");
        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();
        System.out.print("Eslora (en metros): ");
        double eslora = sc.nextDouble();
        System.out.print("Año de fabricación: ");
        int anioFab = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        // Datos del Alquiler
        System.out.println("\n--- DATOS DEL ALQUILER ---");
        System.out.print("Posición del amarre: ");
        String posicion = sc.nextLine();
        
        System.out.print("Fecha inicial (dd/mm/aaaa): ");
        String fechaIniStr = sc.nextLine();
        System.out.print("Fecha final (dd/mm/aaaa): ");
        String fechaFinStr = sc.nextLine();

        // Cálculo de fechas y costos
        LocalDate fechaInicio = LocalDate.parse(fechaIniStr, formatter);
        LocalDate fechaFinal = LocalDate.parse(fechaFinStr, formatter);
        
        long diasOcupacion = ChronoUnit.DAYS.between(fechaInicio, fechaFinal);
        
        // Si la fecha es el mismo día, contamos al menos 1 día
        if (diasOcupacion <= 0) diasOcupacion = 1;

        double precioPorDia = 25000;
        double subtotal = diasOcupacion * precioPorDia;
        double impuestos = subtotal * 0.19; // Supongamos un IVA del 19%
        double totalPagar = subtotal + impuestos;

        // --- IMPRESIÓN DEL RECIBO ---
        System.out.println("\n========================================");
        System.out.println("       RECIBO DE ALQUILER DE AMARRE     ");
        System.out.println("========================================");
        System.out.println("CLIENTE PRINCIPAL: " + nombreCliente);
        System.out.println("ASOCIADOS:         " + cantClientes);
        System.out.println("----------------------------------------");
        System.out.println("BARCO:             " + matricula);
        System.out.println("ESLORA:            " + eslora + " mts");
        System.out.println("AÑO FABRICACIÓN:   " + anioFab);
        System.out.println("----------------------------------------");
        System.out.println("POSICIÓN AMARRE:   " + posicion);
        System.out.println("FECHA INICIO:      " + fechaIniStr);
        System.out.println("FECHA FINAL:       " + fechaFinStr);
        System.out.println("DÍAS TOTALES:      " + diasOcupacion);
        System.out.println("----------------------------------------");
        System.out.println("VALOR DÍA:         $25.000");
        System.out.println("SUBTOTAL:          $" + subtotal);
        System.out.println("IMPUESTOS (19%):   $" + impuestos);
        System.out.println("TOTAL A PAGAR:     $" + totalPagar);
        System.out.println("========================================");
        
        sc.close();
    }
}
