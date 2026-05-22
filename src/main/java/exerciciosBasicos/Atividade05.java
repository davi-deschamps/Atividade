/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 5. Implemente um algoritmo que realize os cálculos da fórmula de Bhaskara e imprima os valores de X 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade05 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        double a;
        double b;
        double c;
        double delta;
        double raizDelta = 0;
        double x1;
        double x2;
        int i = 0;
        
        // Informa o que o usuario terá que fazer
        System.out.println("Cálculos da fórmula de Bhaskara, o cálculo é ax2+bx+c=0, para isso...");
        
        // Pede o valor de a
        System.out.print("Digite o valor de a: ");
        a = teclado.nextDouble();
        
        // Pede o valor de b
        System.out.print("Digite o valor de b: ");
        b = teclado.nextDouble();
        
        // Pede o valor de c
        System.out.print("Digite o valor de c: ");
        c = teclado.nextDouble();
        
        // Calcula o delta
        delta = (b * b) - (4 * a * c);
        
        // Verifica se existe raiz real
        if (delta < 0) {

            System.out.println("Não existe raiz real.");

        } else {

            // Procura a raiz quadrada do delta (usando while (enquanto) para não usar biblioteca)
            // O laço funciona até o contador (i) chegar no numero de delta achando a raiz ele para
            while (i * i <= delta) {

                // Encontrar o número multiplicado por ele mesmo
                if (i * i == delta) {

                    raizDelta = i;
                }

                i++;
            }

            // Calcula X1 valor +
            x1 = (-b + raizDelta) / (2 * a);

            // Calcula X2 valor -
            x2 = (-b - raizDelta) / (2 * a);

            // Exibi os resultados ao usuario
            System.out.println("X1 = " + x1);
            System.out.println("X2 = " + x2);
        }
        
        
        
    }

}
