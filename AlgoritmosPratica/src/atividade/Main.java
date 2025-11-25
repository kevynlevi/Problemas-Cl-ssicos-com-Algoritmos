/* Arquivo main */

package atividade;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===== MENU DE ALGORITMOS =====");
            System.out.println("1 - Calcular Troco (Guloso)");
            System.out.println("2 - Mochila Fracionária");
            System.out.println("3 - Quick Sort (Ordenação)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    Algoritmos.calcularTroco(sc);
                    break;

                case 2:
                    Algoritmos.mochilaFracionaria(sc);
                    break;

                case 3:
                    Algoritmos.quickSortMenu(sc);
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
