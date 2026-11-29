public class Acessorio extends Peca {

    public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    public void venda() {
        try {
            System.out.print("Digite quantas " + getDescricao() + " serao vendidas:");
            int qtdVendida = Integer.parseInt(AppEstoque.scanner.nextLine());

            if (qtdVendida <= 0) {
                System.out.println("A quantidade vendida deve ser maior que zero.");
            } else if (qtdVendida > getQuantidade()) {
                System.out.println("Estoque insuficiente. Disponível: " + getQuantidade());
            } else {
                setQuantidade(getQuantidade() - qtdVendida);
                System.out.println("Venda de " + qtdVendida + " " + getDescricao() + " realizada com sucesso");
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite um número inteiro valido.");
        }
    }
}