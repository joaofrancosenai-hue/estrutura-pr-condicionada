package estrutura_pré_condicionada;

import java.util.Scanner;

public class Exercício05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int soma = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o número " + i + ": ");
            int numero = ler.nextInt();
            soma += numero;
        }

        System.out.println("A soma dos números é: " + soma);

        ler.close();
    }
}