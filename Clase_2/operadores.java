package Clase_2;

public class operadores {
    public static void main(String[] args) {
        
        final double IVA =0.19;
        final int DIAS_SEMANA = 7;
        System.out.println("El valor del IVA es: " + IVA);
        System.out.println("El número de dias en la semana son: " + DIAS_SEMANA);

        // Suma
        int a = 5;
        int b = 10;
        int suma = a + b;
        System.out.println("la suma de: " + a + " y " + b + " es: " + suma);

        // Resta
        int resta = a - b;
        System.out.println("la resta de: " + a + " y " + b + " es: " + resta);

        // Multiplicación
        int Multiplicación = a * b;
        System.out.println("la multiplicación de: " + a + " y " + b + " es: " + Multiplicación);

         // División
        int division = a / b;
        System.out.println("la división de: " + a + " y " + b + " es: " + division);

        // Módulo
        int modulo = b % a;
        System.out.println("El modulo de: " + b + " y " + a + " es: " + modulo);
    }
    
}
