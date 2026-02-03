package aula3;

import java.util.Scanner;

public class IfElse {
    static void main() {

        Scanner sc = new Scanner(System.in);

        IO.println("Digite a nota 1"); // saida de texto no terminal
        double n1 = sc.nextDouble(); // entrada de informações o terminal

        IO.println("Digite a nota 2");
        double n2 = sc.nextDouble();

        IO.println("Digite a nota 3");
        double n3 = sc.nextDouble();

        double media = (n1+n2+n3)/3; // calculo da média

        if (media < 4){
            IO.println("Reprovado, sua nota é " + media);
        } else if (media <= 6) {
            IO.println("Recuperação, sua nota é " + media);
        }else {
            IO.println("Aprovado, sua nota é " + media);
        }
    }
}
