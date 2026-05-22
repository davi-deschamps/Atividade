/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 3. Monte um algoritmo que receba dois números, realize a subtração entre eles e retorne o valor absoluto (positivo) da operação. 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade03 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        double n1;
        double n2;
        double resultado;

        // Informa o que o usuario terá que fazer
        System.out.println("Subtração que retorna o valor positivo, para isso...");
        
        // Pede o primeiro numero
        System.out.print("Digite o primeiro número: ");
        n1 = teclado.nextDouble();

        // Pede o segundo numero
        System.out.print("Digite o segundo número: ");
        n2 = teclado.nextDouble();

        // Calcula e faz a subtração
        resultado = n1 - n2;

        // Verifica se o numero é negativo e se for transforma ele em positivo 
        if (resultado < 0) {

            resultado = resultado * -1;

        }

        // Exibe o resultado para o usuario 
        System.out.println("Resultado da subtração: " + resultado);

    }

}
