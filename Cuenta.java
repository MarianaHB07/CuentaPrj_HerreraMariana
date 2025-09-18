
/**
 * Write a description of class Cuenta here.
 * 
 * @author: Mariana Herrera
 * @version (a version number or a date)
 */

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Cuenta
{
    // instance variables - replace the example below with your own
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    
    private static int cantCuentasCreadas = 0;

    /**
     * Constructor for objects of class Cuenta
     */
    
    public Cuenta(String nombreCuentaHabiente, double pSaldo) 
    {
        // initialise instance variables
        
        cantCuentasCreadas++;
        saldo = pSaldo;
        this. nombreCuentaHabiente = nombreCuentaHabiente;
        fechaCreacion = determinarFechaActual();
        codCuenta = "cta-" + cantCuentasCreadas;
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
    }
    
    public Cuenta(double pSaldo) 
    { 
         this("", pSaldo);    
    }
    
    /**
     * An example of a method - replace this comment with your own
     * 
     * @param  y   a sample parameter for a method
     * @return     the sum of x and y 
     */
    
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente)
    {
        nombreCuentaHabiente = pNombreCuentaHabiente;
    }
    public String getCodCuenta()
    {
        return codCuenta; 
    }
    public double getSaldo()
    {
        return saldo;
    }
    public static int getCantCuentasCreadas() 
    {
        return cantCuentasCreadas; 
    }
    public double depositar (double monto)
    {
        if (monto > 0) {       
            saldo += monto;
            cantDepositosRealizados ++;
        }
            return saldo;
    }
    public double retirar (double monto)
    {
        if (validarRetiro(monto)) {
            saldo -= monto;  
            cantRetirosExitososRealizados ++;
        }
            return saldo; 
    }
     public boolean validarRetiro(double monto) 
    {
        if(monto > 0 && monto <= saldo) {
             return true;
        } else {
            return false;
        }
    
    }
    private String determinarFechaActual() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        return formatoFecha.format(fecha);
    }
    public String toString ()
    {
     String msg = "";
    
        msg += "========== Estado de la cuenta ==========\n";
        msg += "Número de cuenta: " + codCuenta + "\n";
        msg += "saldo: " + saldo + "\n";
        msg += "Nombre de la cuenta Habiente: " + nombreCuentaHabiente +"\n";
        msg += "Fecha de creación:" + fechaCreacion + "\n";
        msg += "Cantidad de depósitos realizados: " + cantDepositosRealizados + "\n";
        msg += "Cantidad de retiros exitosos realizados: " + cantRetirosExitososRealizados + "\n";
        msg += "===========================\n\n";
    
        return msg;
    }
}
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    