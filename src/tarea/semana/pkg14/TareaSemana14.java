
package tarea.semana.pkg14;

import java.util.Scanner;

public class TareaSemana14 {

   public static double calcularPromedio(double nota1, double nota2, double nota3) {
       double promedio = (nota1 + nota2 + nota3) / 3;
       return promedio;
    
}
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();
        
        
       System.out.println("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();
        
        
        System.out.println("Ingrese la tercera nota: ");
        double n3 = sc.nextDouble();
        
        
        double resultado = calcularPromedio(n1, n2, n3);
        
        System.out.println("El promedio es: " + resultado);
                
        
    }
    
}
