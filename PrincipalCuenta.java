
/**
 * Write a description of class PrincipalCuenta here.
 * 
 * @author Mariana Herrera B 
 * @version (a version number or a date)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class PrincipalCuenta
{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); 
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1;
        
        System.out.println("======================================");
        System.out.println("   CLI - Clase Cuenta");
        System.out.println("======================================");
        
    
        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal"); 
            System.out.println("1) Crear Cuenta"); 
            System.out.println("2) Conocer la cantidad de Cuentas Creadas"); 
            System.out.println("3) Listar Cuentas"); 
            System.out.println("4) Seleccionar Cuenta actual"); 
            System.out.println("5) Depositar"); 
            System.out.println("6) Retirar"); 
            System.out.println("7) Consultar Saldo"); 
            System.out.println("8) Consultar Estado (toString)"); 
            System.out.println("0) Salir"); 
            String op = sc.nextLine().trim();
            
            switch (op) {
                case "1": { // crear cuenta 
                    System.out.print("Ingresar nombre de Cuenta Habiente (enter para dejar vacio: )");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Ingrese Saldo:");
                    String saldo = sc.nextLine().trim();
                    Cuenta c;
                    
                    double p;
                    try { 
                        p = Double.parseDouble(saldo);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, se usará 0");
                        p = 0;
                    }
                    if (nombre.isEmpty()) {
                        c = new Cuenta(p);
                    } else {
                        c = new Cuenta(nombre, p);
                    }
                    cuentas.add(c);
                    actual = cuentas.size() - 1;
                    System.out.println("Cuenta creada y seleccionada (índice " + actual + ").");
                    break;
                }
                
                case "2": { // Conocer la cantidad de Cuentas Creadas
                    System.out.println("Cuentas creadas: "+ Cuenta.getCantCuentasCreadas()+ ".");
                    break;
                }
                
                case "3": { // Listar Cuentas
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.println("Índice | código | saldo");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            System.out.printf("  %d    | %s | %.2f%n",
                                    i,
                                    c.getCodCuenta(),
                                    c.getSaldo());
                        }
                    }
                    break;
                }
                
                case "4": {//Seleccionar Cuenta actual
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    }
                    System.out.print("Índice de la cuenta a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta índice " + actual + " seleccionada.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                
                case "5": { //Depositar
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    } 
                    
                    System.out.print("Indique el monto a depositar: ");
                    String monto = sc.nextLine().trim();
                
                    double p;
                    try { 
                        p = Double.parseDouble(monto);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se relizó el depósito");
                        
                        break;
                    }
                    
                    Cuenta c = cuentas.get(actual);
                    c.depositar(p); 
                    System.out.println("Deposito relizado con éxito");
                    break;
                }
  
                case "6": { // Retirar
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    } 
                    
                    System.out.print("Indique el monto a retirar: ");
                    String monto = sc.nextLine().trim();
                
                    double p;
                    try { 
                        p = Double.parseDouble(monto);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se relizó el retiro");
                        
                        break;
                    }
                    
                    Cuenta c = cuentas.get(actual);
                    c.retirar(p); 
                    System.out.println("Retiro relizado con éxito");
                }
                
                case "7":{  //Consultar Saldo
                     if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    } 
                    
                    System.out.println("Su saldo actual es:" + cuentas.get(actual).getSaldo());
                    break;
                }
            
                case "8": { // Consultar Estado (toString)"
            
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    } 
                    
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }
                
                case "0": {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
                
            }    
        }
        sc.close();
    }
}
    
 




