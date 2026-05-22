/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosBasicos;

/**
 *
 * @author david
 */
// 6. Implemente um algoritmo que receba as medidas dos catetos de um triangulo retângulo,
// e imprima o valor da hipotenusa (teorema de Pitágoras). 
// Linguagem utilizada é Java
// Biblioteca auxiliar para poder usar o Scanner
import java.util.Scanner;

public class Atividade06 {

    public static void main(String[] args) {

        // Scanner para ler os dados informados pelo usuario
        Scanner teclado = new Scanner(System.in);

        // Declarando as variaveis
        double cateto1;
        double cateto2;
        double hipotenusa = 0;
        double soma = 0;
        double i = 0;

        // Informa o que o usuario terá que fazer
        System.out.println("Cálculos do Teorema de Pitágoras, informe as medidas dos catetos de um triangulo retandgulo, a fórmula é hipotenusa2 = 1cateto2 + 2cateto2, para isso...");

        // Pede o valor do cateto A
        System.out.print("Digite o valor do cateto 1: ");
        cateto1 = teclado.nextDouble();

        // Pede o valor do cateto B
        System.out.print("Digite o valor do cateto 2: ");
        cateto2 = teclado.nextDouble();

        // Faz o calculo dos catetos 
        soma = ((cateto1 * cateto1) + (cateto2 * cateto2));

        // Descobre a raiz quadrada do valor da soma
        while (i * i <= soma) {

            // Encontrar o número multiplicado por ele mesmo
            if (i * i == soma) {

                hipotenusa = i;
            }

            i++;
        }

        // Exibi o resultado da Hipotenusa ao usuario
        System.out.println("Resultado da Hipotenusa: " + hipotenusa);

    }

}
