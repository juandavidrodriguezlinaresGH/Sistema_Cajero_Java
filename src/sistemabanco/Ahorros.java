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
public class Ahorros extends Cuenta {
      public Ahorros() {

        super();
    }

    protected void retirarAhorros() {
        double cantidadRetirar = Double.parseDouble(JOptionPane.showInputDialog("Ingrese valor a retirar "));
       
        if (cantidadRetirar > saldo || cantidadRetirar <= 0   ) {
            JOptionPane.showMessageDialog(null, "Fondos insuficientes ");
            
          
            

        } else {
            

            saldo = saldo - cantidadRetirar;
            JOptionPane.showMessageDialog(null, "Retiro " + cantidadRetirar 
                    +"\n "+ "Su saldo es " + saldo);

        }

    }

    
}
