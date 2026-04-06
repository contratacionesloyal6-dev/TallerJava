package com.mycompany.mavenproject1;

import java.util.Scanner;

public class SistemaBancario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Datos del Cliente y Cuenta
        String nombres, apellidos, representante = "N/A", tipoCuenta = "";
        int edad, opcion, tipoC;
        double saldo = 0, totalComisionesMes = 0, totalRendimientosMes = 0;
        boolean cuentaAbierta = false;

        do {
            System.out.println("\n--- CAJERO Y GESTIÓN BANCARIA ---");
            System.out.println("1. Apertura de Cuenta");
            System.out.println("2. Transferencias / Depósitos");
            System.out.println("3. Cajero Automático (Retiros)");
            System.out.println("4. Cierre de Mes (Estado de Cuenta)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1: // APERTURA
                    System.out.print("Nombres: "); nombres = sc.nextLine();
                    System.out.print("Apellidos: "); apellidos = sc.nextLine();
                    System.out.print("Edad: "); edad = sc.nextInt();
                    if (edad < 18) {
                        sc.nextLine();
                        System.out.print("Nombres y Apellidos del representante: ");
                        representante = sc.nextLine();
                    }
                    
                    System.out.println("Tipo de cuenta: 1. Ahorros / 2. Corriente");
                    tipoC = sc.nextInt();
                    tipoCuenta = (tipoC == 1) ? "Ahorros" : "Corriente";
                    
                    System.out.print("Monto inicial de apertura: ");
                    double inicial = sc.nextDouble();
                    
                    if (tipoC == 2 && inicial < 200000) {
                        System.out.println("Error: El monto mínimo para cuenta Corriente es 200.000 COP.");
                    } else {
                        saldo = inicial;
                        cuentaAbierta = true;
                        System.out.println("¡Cuenta de " + tipoCuenta + " abierta con éxito!");
                    }
                    break;

                case 2: // TRANSFERENCIAS / DEPÓSITOS
                    if (!cuentaAbierta) { System.out.println("Primero abra una cuenta."); break; }
                    System.out.print("Monto a depositar/transferir a su cuenta: ");
                    double montoDep = sc.nextDouble();
                    double comisionDep = 0;

                    if (tipoCuenta.equals("Corriente")) {
                        if (montoDep < 500000) comisionDep = 7000;
                        else if (montoDep < 2000000) comisionDep = 5000 + (montoDep * 0.02);
                        else if (montoDep <= 10000000) comisionDep = 4000 + (montoDep * 0.02);
                        else comisionDep = montoDep * 0.033;
                    } else { // Ahorros
                        if (montoDep >= 500000 && montoDep < 2000000) comisionDep = 3000 + (montoDep * 0.01);
                        else if (montoDep >= 2000000 && montoDep <= 10000000) comisionDep = 2000 + (montoDep * 0.005);
                        else if (montoDep > 10000000 && montoDep < 100000000) comisionDep = montoDep * 0.018;
                        else if (montoDep >= 100000000) comisionDep = montoDep * 0.02;
                    }
                    
                    saldo += (montoDep - comisionDep);
                    totalComisionesMes += comisionDep;
                    System.out.println("Depósito exitoso. Comision aplicada: $" + comisionDep);
                    break;

                case 3: // CAJERO AUTOMÁTICO
                    if (!cuentaAbierta) { System.out.println("Primero abra una cuenta."); break; }
                    System.out.print("Monto a retirar: ");
                    double retiro = sc.nextDouble();
                    System.out.println("¿Cajero del banco? (1: Sí / 2: Otro banco)");
                    int tipoCajero = sc.nextInt();
                    
                    double costoCajero = (tipoCajero == 1) ? 0 : 4500;
                    
                    if (saldo >= (retiro + costoCajero)) {
                        saldo -= (retiro + costoCajero);
                        totalComisionesMes += costoCajero;
                        System.out.println("Retiro exitoso.");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;

                case 4: // CIERRE DE MES
                    if (!cuentaAbierta) { System.out.println("No hay datos para cerrar el mes."); break; }
                    
                    double cobroMantenimiento = 0;
                    if (tipoCuenta.equals("Corriente")) {
                        cobroMantenimiento = saldo * 0.015;
                    } else {
                        // Rendimiento anual 2.2%, pasamos a mensual aproximado (2.2 / 12)
                        totalRendimientosMes = saldo * (0.022 / 12);
                    }
                    
                    saldo = saldo - cobroMantenimiento + totalRendimientosMes;

                    System.out.println("\n========= ESTADO DE CUENTA (CIERRE) =========");
                    System.out.println("Tipo: " + tipoCuenta);
                    System.out.println("Saldo Final: $" + saldo);
                    System.out.println("Comisiones por transacciones: $" + totalComisionesMes);
                    if (tipoCuenta.equals("Corriente")) 
                        System.out.println("Mantenimiento (1.5%): $" + cobroMantenimiento);
                    else 
                        System.out.println("Rendimientos ganados: $" + totalRendimientosMes);
                    System.out.println("=============================================");
                    
                    // Reiniciar contadores para el nuevo mes
                    totalComisionesMes = 0;
                    totalRendimientosMes = 0;
                    break;
            }
        } while (opcion != 5);
        
        sc.close();
    }
}
