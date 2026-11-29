public abstract class Peca implements Item {
    private String descricao;
    private int quantidade;
    private int estoqueMinimo;
    private int estoqueMaximo;

    public Peca(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.estoqueMaximo = estoqueMaximo;
    }

    public abstract void venda();

    public void reposicaoEstoque() {
        if (this.quantidade < this.estoqueMinimo) {
            System.out.println("Estoque baixo (" + this.estoqueMinimo + "). Realizando reposição");
            this.quantidade = this.estoqueMaximo;
        }
    }

    public void mostrarEstoque() {
        System.out.println(descricao + "Estoque atual: " + quantidade + " (Minimo: " + estoqueMinimo + " Maximo: " + estoqueMaximo + ")");
    }

    // getters e setters

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }

    public int getEstoqueMaximo() {
        return estoqueMaximo;
    }

    public void setEstoqueMaximo(int estoqueMaximo) {
        this.estoqueMaximo = estoqueMaximo;
    }
}