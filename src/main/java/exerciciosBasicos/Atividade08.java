/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 8. Implemente um algoritmo que receba um número X, e imprima sua multiplicação de 1 até 9 (tabuada).
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade08 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        int n;
        int resultado;
        int i = 1;

        // Informa o que o usuario terá que fazer
        System.out.println("Tabuada de 1 ao 9, para isso...");

        // Pede o valor do numero
        System.out.print("Digite o valor do número: ");
        n = teclado.nextInt();

        // Laço de repetição para exibir o resultado das mutiplicações 
        while (i <= 9) {

            // Calculo da mutiplicação
            resultado = n * i;

            // Exibi resultado da multiplicação para o usuario
            System.out.println(n + "x" + i + "=" + resultado);

            // Contador 
            i++;

        }

    }

}
