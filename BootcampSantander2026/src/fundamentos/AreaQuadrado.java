//Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

package fundamentos;
import java.util.Scanner;
public class AreaQuadrado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vamos Calcular a área de um quadrado!");
        System.out.println("Digite o tamanho do lado do quadrado: ");
        int lado = scanner.nextInt();
        System.out.println("O valor da área é: " + lado*lado);




    }
}