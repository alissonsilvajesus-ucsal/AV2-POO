public class RoupaTamanhoUnico extends Peca {

    public RoupaTamanhoUnico(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    public void venda() {
        if (getQuantidade() > 0) {
            setQuantidade(getQuantidade() - 1);
            System.out.println("Venda de 1 unidade de " + getDescricao() + " realizada com sucesso!");
        } else {
            System.out.println("Produto sem estoque disponivel.");
        }
    }
}