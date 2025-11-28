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
public class corriente extends Cuenta {

    private double lineaCredito = 1000000;

    public corriente() {
        super();

    }

    protected void retirarCorriente() {
        double cantidadRetirar = Double.parseDouble(JOptionPane.showInputDialog("Ingrese valor a retirar "));

        if( cantidadRetirar <= 0){
              JOptionPane.showMessageDialog(null, "Su cantidad debe ser mayor a 0");}else{
            
        if (saldo == 0 || cantidadRetirar > saldo ) {
           
            
            JOptionPane.showMessageDialog(null, "Fondos insuficientes " + "\n" + "Desea solicitar un prestamo por dicha cantidad");
            String validacion = JOptionPane.showInputDialog("(S)-N");
            char tipo = validacion.charAt(0);
            switch (tipo) {
                case 'S', 's' -> {
                    if (cantidadRetirar > lineaCredito) {

                        JOptionPane.showMessageDialog(null, "No puede retirar mas del limite");
                    } else {
                        lineaCredito -= cantidadRetirar;
                        saldo += cantidadRetirar;
                        JOptionPane.showMessageDialog(null, "Ahora puede reirar " + cantidadRetirar + "De su saldo");
                        JOptionPane.showMessageDialog(null, "su Linea de cretido es de " + lineaCredito);

                    }
                }
                case 'N', 'n' -> {
                    JOptionPane.showMessageDialog(null, "Gracias por entrar al cajero ");
                }
                default -> {

                    JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
                    retirarCorriente();
                }
            }

        } 
      
        
        else {
            

            saldo = saldo - cantidadRetirar;
            JOptionPane.showMessageDialog(null, "Retiro " + cantidadRetirar
                    + "\n " + "Su saldo es " + saldo);

        }

    }
    }

    protected double consultarCredito() {
        return lineaCredito;
    }

    protected void PagarCredito() {
        double abono = Double.parseDouble(JOptionPane.showInputDialog("Ingrese valor para abonar  "));

        if (abono > 0 &&   saldo > 0 && abono <= saldo) {

            lineaCredito += abono;
            saldo -= abono;
           
            if (lineaCredito > 1000000) {
                JOptionPane.showMessageDialog(null, "No se puede ingresar mas de lo que debe  ");
                lineaCredito -= abono;
                saldo += abono;

            }else{
            JOptionPane.showMessageDialog(null, "abono  " + abono);
            }

           
        } else {
            JOptionPane.showMessageDialog(null, "  debe contar con un saldo > 0  y no abonar mas de 1000000");

        }

    }

}
