/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemabanco;

import javax.swing.JOptionPane;

/**
 *
 * @author JOHANNA
 */
public class SistemaBanco {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        char tipo;

        do {
            menuInicial();
            String validacion = JOptionPane.showInputDialog("Ahorros(A)-Corriente(C)   " + "\n" + "(S-> para salir )");
            tipo = validacion.charAt(0);

            switch (tipo) {

                case 'A', 'a' -> {
                    Ahorros a1 = new Ahorros();

                    int opcion = 0;
                    do {
                        menuCuentas();

                        opcion = Integer.parseInt(JOptionPane.showInputDialog("Opcion"));
                        switch (opcion) {
                            case 1 -> {
                                JOptionPane.showMessageDialog(null, "Su saldo es " + a1.consultarSaldo());
                            }
                            case 2 -> {
                                a1.depositar();
                            }

                            case 3 -> {
                                a1.retirarAhorros();
                            }
                            case 4 -> {
                                JOptionPane.showMessageDialog(null, "Gracias por confiar en nosotros ");
                            }
                            default -> {
                                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida  ");
                            }

                        }
                    } while (opcion != 4);

                }
                case 'C', 'c' -> {
                       
                    corriente c1 = new corriente();
                    int opcion = 0;

                    do {
                        menuCuentaCorriente();
                        opcion = Integer.parseInt(JOptionPane.showInputDialog("Opcion"));
                        switch (opcion) {
                            case 1 -> {
                                JOptionPane.showMessageDialog(null, "Su saldo es " + c1.consultarSaldo());
                            }
                            case 2 -> {
                            
                                JOptionPane.showMessageDialog(null, "Su credito maximo  es de  " + c1.consultarCredito());
                            }

                            case 3 -> {
                                c1.depositar();
                            }

                            case 4 -> {
                                c1.retirarCorriente();

                            }
                            case 5->{
                                c1.PagarCredito();
                            }
                            case 6 -> {
                                JOptionPane.showMessageDialog(null, "Gracias por confiar en nosotros ");
                            }
                            default -> {
                                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida  ");
                            }
                        }

                    } while (opcion != 6);

                }
                case 'S', 's' -> {
                    JOptionPane.showMessageDialog(null, "Gracias por confiar en nosotros ");

                }
                default -> {
                    JOptionPane.showMessageDialog(null, "Ingrese cuenta valida ");

                }

            }
        } while (tipo != 'S' && tipo != 's');

    }

    static void menuCuentas() {
        JOptionPane.showMessageDialog(null, "Bienvenido a su cuenta de Ahorros desea  : " + "\n" + "1. Conusultar Saldo"
                + "\n" + "2. Depositar "
                + "\n" + "3. Retirar "
                + "\n" + "4. Salir  "
                + "\n" + "Ingrese una Opcion");

    }

    static void menuCuentaCorriente() {
        JOptionPane.showMessageDialog(null, "Bienvenido a su cuenta Corriente cdesea  : "
                + "\n" + "1. Conusultar Saldo"
                + "\n" + "2. Consultar Linea de Credito "
                + "\n" + "3. Depositar "
                + "\n" + "4. Retirar "
                + "\n" + "5. Pagar Credito "
                + "\n" + "6. Salir  "
                + "\n" + "Ingrese una Opcion");

    }

    static void menuInicial() {
        JOptionPane.showMessageDialog(null, "Sistema Cajero");

        JOptionPane.showMessageDialog(null, "Ingrese su tipo de cuenta ");

    }

}
