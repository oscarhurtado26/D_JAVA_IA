import java.util.Scanner;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        
        // Declarar variable
        int edad;
        double salario;
        float promedio;
        char sexo;
        boolean estado;
        String nombre;
        
        // entrada de datos por ventana emergente
        edad = Integer.parseInt(JOptionPane.showInputDialog("Digite la edad del estudiante: "));
        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite el salario: "));
        promedio = Float.parseFloat(JOptionPane.showInputDialog("Digite el promedio: "));
        sexo = JOptionPane.showInputDialog("Digite el sexo del estudiante: ").charAt(0);
        estado = Boolean.parseBoolean(JOptionPane.showInputDialog("Digite el estado"));
        nombre = JOptionPane.showInputDialog("Digite el nombre el nombre del estudiante");
        
        // salida de datos por ventana emergente
        JOptionPane.showMessageDialog(null, "nombre: " + nombre);
        JOptionPane.showMessageDialog(null, "edad" + edad);
        JOptionPane.showMessageDialog(null, "nombre: " + nombre + "\nEdad: " + edad );


        /* 
        //entrada de datos por consola

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite el nombre del estudiante: ");
        nombre = entrada.nextLine();
        System.out.println("Digite la edad: ");
        edad = entrada.nextInt();
        System.out.println("Digite el salario: ");
        salario = entrada.nextDouble();
        System.out.println("Dgite el sexo: ");
        sexo = entrada.next().charAt(0);
        System.out.println("Digite el estado del estudiante: ");
        estado = entrada.nextBoolean();

        //Salida de datos
        System.out.println("El nombre del estudiante es: " + nombre + " la edad es: " + edad );
        
        */


    }
}
