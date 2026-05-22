/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 7. Implemente um algoritmo que receba um número decimal, e imprima seu valor fatorial (cálculo fatorial). 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade07 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        int n;
        int resultado = 1;

        // Informa o que o usuario terá que fazer
        System.out.println("Cálculos fatoriais, informe um numero inteiro, para isso...");

        // Pede o valor do numero
        System.out.print("Digite o valor do número: ");
        n = teclado.nextInt();

        // Laço de repetição que vai calcular o fatorial, enquanto o n for maior que 1 
        while (n > 1) {

            resultado = resultado * n;

            n--;

        }

        // Exibi o resultado calculo fatorial
        System.out.println("Resultado do cálculo fatorial: " + resultado);

    }

}
