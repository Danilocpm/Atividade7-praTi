public class Produto implements Identificavel<Long> {
    private Long id; // Adicionado o ID
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;


    public Produto(Long id, String nome, double preco, int quantidadeEmEstoque) {
        this.id = id;
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }


    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public double getPreco() { return preco; }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser um valor negativo.");
        }
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser um valor negativo.");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) {
            throw new IllegalArgumentException("O desconto deve estar entre 0 e 50%.");
        }
        double fatorDesconto = 1 - (porcentagem / 100.0);
        this.preco *= fatorDesconto;
    }

    @Override
    public String toString() {
        return String.format("Produto [ID: %d, Nome: %s, Preço: R$%.2f, Estoque: %d unidades]",
                id, nome, preco, quantidadeEmEstoque);
    }
}


