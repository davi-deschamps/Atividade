/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// Questões 1. Monte um algoritmo que receba dois números decimais, e dívida o maior número pelo menor número. 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade01 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        double n1;
        double n2;
        double maior;
        double menor;
        double resultado;

        // Informa o que o usuario terá que fazer
        System.out.println("Divisão de 2 numeros dividindo o maior pelo menor, para isso...");
        
        // Pede o primeiro numero 
        System.out.print("Digite o primeiro número: ");
        n1 = teclado.nextDouble();

        // Pede o segundo numero 
        System.out.print("Digite o segundo número: ");
        n2 = teclado.nextDouble();

        // Verifica qual número é maior
        if (n1 > n2) {

            maior = n1;
            menor = n2;

        } else {

            maior = n2;
            menor = n1;
        }

        // Divide o maior pelo menor
        resultado = maior / menor;

        // Exibe o resultado da conta 
        System.out.println("Resultado da divisão: " + resultado);

    }

}
