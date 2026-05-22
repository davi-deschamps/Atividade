/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 10. Implemente um algoritmo que receba uma sequência de X números e: 
//a) Imprima todos os números em ordem crescente 
//b) Imprima todos os números em ordem decrescente 
//c) Imprima o maior número 
//d) Imprima o menor número 
//e) Imprima a soma dos números 
//f) Imprima a média dos números 
//g) Imprima a soma dos números pares 
//h) Imprima a soma dos números ímpares 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade10 {
    
    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        int quantidade;
        int maior;
        int menor;
        int soma = 0;
        int somaPar = 0;
        int somaImpar = 0;
        double media; 
     

        // Informa o que o usuario terá que fazer
        System.out.println("Informando uma sequencia de números, iremos informar todos os números "
                + "em ordem crescente, todos os números em ordem decrescente, o maior número, o menor número, "
                + "a soma dos número, a média dos números, a soma dos números pares e a soma dos números ímpares, para isso...");

        // Pede a palavra
        System.out.print("Digite a quantidade de números que quer digitar: ");
        quantidade = teclado.nextInt();
        
        // Vetor para guardar os números
        int[] numeros = new int[quantidade];

        // Laço de repetição para recebendo os números
        for (int i = 0; i < quantidade; i++) {

            // Tem que ser i + 1 pois ele começa em 0 
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // Define o primeiro número como maior e menor inicialmente
        maior = numeros[0];
        menor = numeros[0];

        // Laço que percorre os números novamente para fazer os calculos 
        for (int i = 0; i < quantidade; i++) {

            // Soma total
            soma = soma + numeros[i];

            // Verifica maior número
            if (numeros[i] > maior) {

                maior = numeros[i];
            }

            // Verifica menor número
            if (numeros[i] < menor) {

                menor = numeros[i];
            }

            // Verifica números pares novamente usando o % para ver se /2 o resto é = a 0
            if (numeros[i] % 2 == 0) {

                somaPar = somaPar + numeros[i];

            } else {

                // Soma ímpares
                somaImpar = somaImpar + numeros[i];
            }
        }

        // Calcula a media
        media = (double) soma / quantidade;

        // Laço para colcoar os numeros em ordem cresente usando -1 porque o i começa em 0
        for (int i = 0; i < quantidade - 1; i++) {

            for (int ii = 0; ii < quantidade - 1; ii++) {

                // Troca os números de posição
                if (numeros[ii] > numeros[ii + 1]) {

                    int troca = numeros[ii];

                    numeros[ii] = numeros[ii + 1];

                    numeros[ii + 1] = troca;
                }
            }
        }

        // Exibe a ordem crescente ao usuario
        System.out.println("\nOrdem crescente:");

        for (int i = 0; i < quantidade; i++) {

            System.out.println(numeros[i]);
        }

        // Exibe a ordem decrescente ao usuario
        System.out.println("\nOrdem decrescente:");

        for (int i = quantidade - 1; i >= 0; i--) {

            System.out.println(numeros[i]);
        }

        // Exibe o resultados dos demais calculos ao usuario
        System.out.println("\nMaior número: " + maior);

        System.out.println("Menor número: " + menor);

        System.out.println("Soma dos números: " + soma);

        System.out.println("Média: " + media);

        System.out.println("Soma dos pares: " + somaPar);

        System.out.println("Soma dos ímpares: " + somaImpar);
        
        
    }
    
    
}
