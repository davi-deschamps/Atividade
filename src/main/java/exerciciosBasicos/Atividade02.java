/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 2. Monte um algoritmo que receba 5 números, e imprima todos os números ímpares recebidos. 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade02 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando a variavel para pegar o numero (optei por usar um laço de repetição inves de declar as 5 variaveis dos numeros)
        int numero;

        // Informa o que o usuario terá que fazer
        System.out.println("Algoritimo que vai imprimir os números impares, para isso...");
        
        // Laço de repetição para pedir os 5 números
        for (int i = 1; i <= 5; i++) {

            // Pede o numero (tem que usar o .nextInt() pois é uma metodo do scaner para receber/le o numero inteiro)
            System.out.print("Digite o número " + i + ": ");
            numero = teclado.nextInt();

            // Verifica se o número é ímpar (o % é o operador de resto da divisão e o != é operador de diferente)
            if (numero % 2 != 0) {

                // Mostra o número ímpar
                System.out.println("Número ímpar: " + numero);

            }

        }

    }
}
