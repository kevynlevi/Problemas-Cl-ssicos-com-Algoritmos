// arquivo para calculos
package atividade;

import java.util.*;

public class Algoritmos {

//função para calcular o troco
    public static void calcularTroco(Scanner sc) {
        double[] notas = {100, 50, 20, 10, 5, 2, 1,
                          0.50, 0.25, 0.10, 0.05, 0.01};

        System.out.print("Digite o valor total da compra: R$ ");
        double total = sc.nextDouble();

        System.out.print("Digite o valor pago: R$ ");
        double pago = sc.nextDouble();

        if (pago < total) {
            System.out.println("Valor insuficiente!");
            return;
        }

        double troco = pago - total;

        System.out.println("\nTroco total: R$ " + String.format("%.2f", troco));
        System.out.println("Distribuição mínima:");

        for (double n : notas) {
            int qtde = (int) (troco / n);
            if (qtde > 0) {
                System.out.println(qtde + " x R$ " + String.format("%.2f", n));
                troco -= qtde * n;
                troco = Math.round(troco * 100.0) / 100.0;
            }
        }
    }

 //função para calcular a mochila fracionaria
    public static void mochilaFracionaria(Scanner sc) {
        System.out.print("Digite o peso máximo da mochila: ");
        double capacidade = sc.nextDouble();

        System.out.print("Quantidade de itens: ");
        int n = sc.nextInt();

        double[] pesos = new double[n];
        double[] valores = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nItem " + (i+1) + " - peso: ");
            pesos[i] = sc.nextDouble();
            System.out.print("Item " + (i+1) + " - valor: ");
            valores[i] = sc.nextDouble();
        }

        Double[][] itens = new Double[n][3]; 

        for (int i = 0; i < n; i++) {
            itens[i][0] = pesos[i];
            itens[i][1] = valores[i];
            itens[i][2] = valores[i] / pesos[i];
        }

        Arrays.sort(itens, (a, b) -> Double.compare(b[2], a[2]));

        double totalValor = 0;
        double restante = capacidade;

        System.out.println("\nSeleção dos itens (mochila fracionária):");

        for (int i = 0; i < n; i++) {
            if (restante == 0) break;

            double peso = itens[i][0];
            double valor = itens[i][1];

            if (peso <= restante) {
                restante -= peso;
                totalValor += valor;
                System.out.println("Pegou 100% do item " + (i+1) + " (valor = " + valor + ")");
            } else {
                double fração = restante / peso;
                totalValor += valor * fração;
                System.out.println("Pegou " + (fração * 100) + "% do item " + (i+1));
                restante = 0;
            }
        }

        System.out.println("\nValor total máximo carregado: " + totalValor);
    }
 
  //função para colocar os numeros em ordem
    public static void quickSortMenu(Scanner sc) {
        System.out.print("Digite a quantidade de números: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }

        quickSort(arr, 0, n - 1);

        System.out.println("\nArray ordenado:");
        System.out.println(Arrays.toString(arr));
    }


    public static void quickSort(int[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int p = particionar(arr, inicio, fim);
            quickSort(arr, inicio, p - 1);
            quickSort(arr, p + 1, fim);
        }
    }

    public static int particionar(int[] arr, int inicio, int fim) {
        int pivo = arr[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (arr[j] <= pivo) {
                i++;
                int aux = arr[i];
                arr[i] = arr[j];
                arr[j] = aux;
            }
        }

        int aux = arr[i+1];
        arr[i+1] = arr[fim];
        arr[fim] = aux;

        return i+1;
    }
}
