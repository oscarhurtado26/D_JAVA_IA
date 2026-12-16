package Clase_2;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class RepasoClase {
    public static void main(String[] args) {
        
        String nombre;
        int edad;
        float estatura;

        nombre = JOptionPane.showInputDialog("Digite el nombre: ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad: "));
        estatura = Float.parseFloat(JOptionPane.showInputDialog("Ingrese su estatura: "));

        JOptionPane.showMessageDialog(null, "Nombre: " + nombre + "\nedad: " + edad + "\nestatura: " + estatura);

        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el nombre: ");
        nombre = entrada.nextLine();
        System.out.println("Ingrese su edad: ");
        edad = entrada.nextInt();
        System.out.println("Ingrese su estatura: ");
        estatura = entrada.nextFloat();

        System.out.println("Tu nombre es: " + nombre +
            " con edad de: " + edad + " y estatura de: " + estatura
        );
         
        
       

    }
    
}
