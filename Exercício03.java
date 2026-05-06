package estrutura_pré_condicionada;

import java.util.Scanner;

public class Exercício03 {

	public static void main(String[] args) {
		int i = 0;
		String nome;
		Scanner max = new Scanner(System.in);
		System.out.println("Digite o nome do usuário");
		nome = max.nextLine();
		while (i <= 10) {
			System.out.println(nome);
			i++;

		}
		
		max.close();

	}
}
