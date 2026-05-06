package estrutura_pré_condicionada;

import java.util.Scanner;

public class Exercício06 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String nome = ler.nextLine();

        int n = ler.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println(nome);
        }

        ler.close();
    }
}