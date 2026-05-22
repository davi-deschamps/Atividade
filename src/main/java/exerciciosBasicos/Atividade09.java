/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 9. Implemente um algoritmo que dado um texto, e imprima: 
//a) A quantidade de vogais 
//b) A quantidade de consoantes 
//c) A quantidade total de letras 
//d) A quantidade de palavras
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade09 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        String texto;
        int vogal = 0;
        int consoante = 0;
        int letra = 0;
        int palavra = 1;

        // Informa o que o usuario terá que fazer
        System.out.println("Informe um texto que mostraremos a quantidade de vogais, consoantes, letras e palavras, para isso...");

        // Pede a palavra
        System.out.print("Digite o texto: ");
        texto = teclado.nextLine();
        
        // Laço para ir de letra por letra usando texto.length (que pega o texto e diz a quantidade de caracteres)
        for (int i = 0; i < texto.length(); i++) {

            // Pega uma letra do texto (usando charAt(i) que pega a letra do texto na possição de i o contador)
            char umaLetra = texto.charAt(i);

            // Verifica se é letra minúscula ou maiúscula ( || signifca ou para poder verificar tanto letra minuscula quanto maiuscula)
            if ((umaLetra >= 'a' && umaLetra <= 'z') || (umaLetra >= 'A' && umaLetra <= 'Z')) {
                
                // Ja faz a contagem de letras
                letra++;

                // Verifica se é vogal
                if (umaLetra == 'a' || umaLetra == 'A' || umaLetra == 'e' || umaLetra == 'E' || umaLetra == 'i' || umaLetra == 'I'
                   || umaLetra == 'o' || umaLetra == 'O' || umaLetra == 'u' || umaLetra == 'U') {

                    // Soma vogais
                    vogal++;

                } else {

                    // Soma consoantes
                    consoante++;
                }
            }

            // Verifica os espaços para contar palavras
            if (umaLetra == ' ') {

                palavra++;
            }
        }

        // Exibindo os resultados para o usuario
        System.out.println("Quantidade de vogais: " + vogal);
        System.out.println("Quantidade de consoantes: " + consoante);
        System.out.println("Quantidade total de letras: " + letra);
        System.out.println("Quantidade de palavras: " + palavra);


    }

}
