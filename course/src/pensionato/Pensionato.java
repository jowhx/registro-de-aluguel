package pensionato;

import java.util.Locale;
import java.util.Scanner;

import importation.Importated;

public class Pensionato {

	public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println(
            "Você e seus colegas chegaram em um pensionato.\n" +
            "A dona possui 10 quartos disponíveis."
        );

        System.out.print("Quantos quartos serão ocupados? ");
        int n = sc.nextInt();
        sc.nextLine(); // limpa buffer


        Importated[] quartos = new Importated[n];

        double soma = 0.0;

        // entrada de dados
        for (int i = 0; i < quartos.length; i++) {
            System.out.println("\nQuarto " + i);

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Aluguel: ");
            double aluguel = sc.nextDouble();
            sc.nextLine(); // limpa buffer

            quartos[i] = new Importated(nome, email, aluguel);
            soma += aluguel;
        }

       
        System.out.println("\nRELATÓRIO DO PENSIONATO");
        System.out.println("----------------------");

        for (int i = 0; i < quartos.length; i++) {
            System.out.printf(
                "Quarto %d - Nome: %s | Email: %s | Aluguel: %.2f%n",
                i,
                quartos[i].getNome(),
                quartos[i].getEmail(),
                quartos[i].getAluguel()
            );
        }

        System.out.printf("\nTOTAL DE ALUGUÉIS: %.2f%n", soma);

        sc.close();

	}

}
