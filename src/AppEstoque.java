import java.util.Scanner;

public class AppEstoque {
    public static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Item[] estoque = new Item[5];

        estoque[0] = new RoupaPMG("Blusa", 5, 4, 3, 2, 10);
        estoque[1] = new RoupaTamanhoUnico("Vestido", 3, 2, 8);
        estoque[2] = new Acessorio("Colar", 10, 3, 15);
        estoque[3] = new Acessorio("Pulseira", 8, 2, 12);
        estoque[4] = new RoupaTamanhoUnico("Saida de praia", 4, 2, 10);

        int opcao = -1;

        while (opcao != 5) {
            System.out.println("\nCONTROLE DE ESTOQUE");
            for (int i = 0; i < estoque.length; i++) {
                System.out.println(i + " – " + estoque[i].getDescricao());
            }
            System.out.println("5 – Para sair do sistema");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                if (opcao >= 0 && opcao < estoque.length) {
                    System.out.println("\n Operação: " + estoque[opcao].getDescricao());
                    estoque[opcao].venda();
                    estoque[opcao].reposicaoEstoque();

                    System.out.println("Situação atual do item apos operação:");
                    estoque[opcao].mostrarEstoque();
                } else if (opcao == 5) {
                    System.out.println("\nRELATORIO FINAL DE ESTOQUE");
                    for (Item item : estoque) {
                        item.mostrarEstoque();
                    }
                    System.out.println("Sistema encerrado.");
                } else {
                    System.out.println("Opção inválida. Escolha um número entre 0 e 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números inteiros (0 a 5).");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro: " + e.getMessage());
            }
        }
    }
}