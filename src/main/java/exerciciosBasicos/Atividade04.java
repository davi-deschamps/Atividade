/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 4. Monte um algoritmo que receba dois números decimais, e imprima o menor múltiplo comum entre eles. 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade04 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        double n1;
        double n2;
        double resultado;

        // Informa o que o usuario terá que fazer
        System.out.println("Algoritimo que encontra o MMC entre 2 números, para isso...");
        
        // Pede o primeiro numero
        System.out.print("Digite o primeiro número: ");
        n1 = teclado.nextDouble();

        // Pede o segundo numero
        System.out.print("Digite o segundo número: ");
        n2 = teclado.nextDouble();

        // Procura o maior numero 
        if (n1 > n2) {
            resultado = n1;
        } else {
            resultado = n2;
        }

        // Procura o mmc usando o while (true) (enquanto for verdadeiro)
        while (true) {

            // Verifica se o número divide os dois sem resto usando o == (igual a) e o && (e) 
            if (resultado % n1 == 0 && resultado % n2 == 0) {

                // Usa o break para para quando achar o mmc, o break mesmo estando dentro do if ele para o laço do while 
                break;
            }

            // Vai para o próximo número caso não ache o mmc
            resultado++;
        }

        // Exibe o resultado ao usuario 
        System.out.println("MMC = " + resultado);

    }

}
