public class Produto {

    private static int contadorId = 1;

    private int id;
   private String nome;
   private String descricao;
   private double precoCusto;
   private double precoVenda;
   private int quantidadeEstoque;


    public Produto(String nome, String descricao, double precoCusto, double precoVenda, int quantidadeEstoque) {
        this.id = contadorId++;
        this.nome = nome;
        this.descricao = descricao;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
    }

   public int getId(){
        return id;
   }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    @Override
    public String toString() {
        return "\nID: " + getId() +
                "\nNome: " + getNome() +
                "\nDescrição: " + getDescricao() +
                "\nCusto: " + String.format("%.2f",getPrecoCusto())  +
                "\nPreço de venda: " + String.format("%.2f",getPrecoVenda()) +
                "\nEstoque: " + getQuantidadeEstoque();
    }
}
