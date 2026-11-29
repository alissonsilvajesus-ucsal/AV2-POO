public class RoupaPMG implements Item {
    private String descricao;
    private int quantidadeP;
    private int quantidadeM;
    private int quantidadeG;
    private int estoqueMinimo;
    private int estoqueMaximo;

    public RoupaPMG(String descricao, int quantidadeP, int quantidadeM, int quantidadeG, int estoqueMinimo, int estoqueMaximo) {
        this.descricao = descricao;
        this.quantidadeP = quantidadeP;
        this.quantidadeM = quantidadeM;
        this.quantidadeG = quantidadeG;
        this.estoqueMinimo = estoqueMinimo;
        this.estoqueMaximo = estoqueMaximo;
    }

    public void venda() {
        System.out.print("Informe o tamanho vendido (P, M ou G) para " + descricao + ": ");
        String tamanho = AppEstoque.scanner.nextLine().trim().toUpperCase();

        switch (tamanho) {
            case "P":
                if (quantidadeP > 0) {
                    quantidadeP--;
                    System.out.println("Venda de 1 unidade (Tamanho P) realizada com sucesso.");
                } else {
                    System.out.println("Tamanho P sem estoque.");
                }
                break;
            case "M":
                if (quantidadeM > 0) {
                    quantidadeM--;
                    System.out.println("Venda de 1 unidade (Tamanho M) realizada com sucesso.");
                } else {
                    System.out.println("Tamanho M sem estoque.");
                }
                break;
            case "G":
                if (quantidadeG > 0) {
                    quantidadeG--;
                    System.out.println("Venda de 1 unidade (Tamanho G) realizada com sucesso.");
                } else {
                    System.out.println("Tamanho G sem estoque.");
                }
                break;
            default:
                System.out.println("Tamanho invalido. Digite apenas P, M ou G.");
                break;
        }
    }

    public void reposicaoEstoque() {
        if (quantidadeP < estoqueMinimo) {
            System.out.println("Tamanho P abaixo do mínimo. Repondo estoque.");
            quantidadeP = estoqueMaximo;
        }
        if (quantidadeM < estoqueMinimo) {
            System.out.println("Tamanho M abaixo do mínimo. Repondo estoque.");
            quantidadeM = estoqueMaximo;
        }
        if (quantidadeG < estoqueMinimo) {
            System.out.println("Tamanho G abaixo do mínimo. Repondo estoque.");
            quantidadeG = estoqueMaximo;
        }
    }

    public void mostrarEstoque() {
        System.out.println(descricao + "Estoque P: " + quantidadeP + " M: " + quantidadeM + " G: " + quantidadeG
                + " (Minimo: " + estoqueMinimo + " Maximo: " + estoqueMaximo + ")");
    }

    public String getDescricao() {
        return descricao;
    }
}