package estrutura_pré_condicionada;

import java.util.Scanner;

public class Exercício04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int contador = 0;

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            int idade = ler.nextInt();

            if (idade >= 18) {
                contador++;
            }
        }

        System.out.println("Quantidade de pessoas maiores de idade: " + contador);

        ler.close();
    }
}