/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabanco;

import javax.swing.JOptionPane;

/**
 *
 * @author JOHANNA
 */
public class Cuenta {

    private int numerodeCuenta;
    private String nombreCompleto;
    private int cedula;
    double saldo;

    public Cuenta() {

        String nombre = JOptionPane.showInputDialog("Ingrese su nombre completo");
        this.nombreCompleto = nombre;
        int cedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su numero de cedula"));
        this.cedula = cedula;
        int numeroCuenta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su numero de cuenta"));
        this.numerodeCuenta = numeroCuenta;

    }

    protected void depositar() {
        double cantidadDepositar = Double.parseDouble(JOptionPane.showInputDialog("Ingrese valor a depositar "));

        if (cantidadDepositar > 0) {

            saldo = saldo + cantidadDepositar;
            JOptionPane.showMessageDialog(null, "Deposito " +cantidadDepositar);
        } else {
            JOptionPane.showMessageDialog(null, "Su cantidad necesita ser >0");
            depositar();

        }

    }

    protected double consultarSaldo(){
           return saldo;
    
    }
    
    
}

