/*Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela
a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"*/
package fundamentos;

import java.util.Scanner;

public class SaudacaoIdade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, digite seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("Olá "+ nome + ", você tem " + idade + " anos");

    }

}