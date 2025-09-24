import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

// --- OBJETOS DE VALOR E ENUMS ---


enum Moeda {
    BRL("R$");

    private final String simbolo;

    Moeda(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}


final class Dinheiro {
    private final BigDecimal valor;
    private final Moeda moeda;

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        Objects.requireNonNull(valor, "Valor não pode ser nulo.");
        Objects.requireNonNull(moeda, "Moeda não pode ser nula.");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo.");
        }
        this.valor = valor;
        this.moeda = moeda;
    }

    // Métodos que realizam operações e RETORNAM UMA NOVA INSTÂNCIA
    public Dinheiro adicionar(Dinheiro outro) {
        if (!this.moeda.equals(outro.moeda)) throw new IllegalArgumentException("Moedas incompatíveis.");
        return new Dinheiro(this.valor.add(outro.valor), this.moeda);
    }

    public Dinheiro multiplicar(int quantidade) {
        return new Dinheiro(this.valor.multiply(BigDecimal.valueOf(quantidade)), this.moeda);
    }

    public Dinheiro aplicarDesconto(BigDecimal porcentagem) {
        BigDecimal fator = BigDecimal.ONE.subtract(porcentagem.divide(new BigDecimal("100")));
        BigDecimal novoValor = this.valor.multiply(fator).setScale(2, RoundingMode.HALF_EVEN);
        return new Dinheiro(novoValor, this.moeda);
    }

    public BigDecimal getValor() { return valor; }
    public Moeda getMoeda() { return moeda; }

    @Override
    public String toString() {
        return String.format("%s %.2f", moeda.getSimbolo(), valor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) o;
        return valor.compareTo(dinheiro.valor) == 0 && moeda == dinheiro.moeda;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, moeda);
    }
}


final class Product {
    private final String nome;
    private final Dinheiro preco;

    public Product(String nome, Dinheiro preco) {
        this.nome = Objects.requireNonNull(nome);
        this.preco = Objects.requireNonNull(preco);
    }

    public String getNome() { return nome; }
    public Dinheiro getPreco() { return preco; }

    @Override
    public String toString() { return String.format("Produto['%s', Preço: %s]", nome, preco); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product produto = (Product) o;
        return nome.equals(produto.nome) && preco.equals(produto.preco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, preco);
    }
}


final class ItemCarrinho {
    private final Product produto;
    private final int quantidade;

    public ItemCarrinho(Product produto, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        this.produto = Objects.requireNonNull(produto);
        this.quantidade = quantidade;
    }

    public Dinheiro getSubtotal() {
        return produto.getPreco().multiplicar(quantidade);
    }

    public Product getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }

    @Override
    public String toString() { return String.format("%dx %s (Subtotal: %s)", quantidade, produto.getNome(), getSubtotal()); }
}


// --- CLASSE PRINCIPAL DO CARRINHO (IMUTÁVEL) ---

final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final Dinheiro cupomDesconto;

    // Construtor para um carrinho vazio
    public Carrinho() {
        this.itens = Collections.emptyList();
        this.cupomDesconto = new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
    }

    // Construtor privado usado internamente para criar novas instâncias
    private Carrinho(List<ItemCarrinho> itens, Dinheiro cupomDesconto) {
        // Defensive copy: cria uma nova lista para garantir imutabilidade
        this.itens = new ArrayList<>(itens);
        this.cupomDesconto = cupomDesconto;
    }

    // --- OPERAÇÕES QUE RETORNAM UM NOVO CARRINHO ---

    public Carrinho adicionarItem(Product produto, int quantidade) {
        List<ItemCarrinho> novosItens = new ArrayList<>(this.itens);

        Optional<ItemCarrinho> itemExistente = novosItens.stream()
                .filter(item -> item.getProduto().equals(produto))
                .findFirst();

        if (itemExistente.isPresent()) {
            ItemCarrinho item = itemExistente.get();
            novosItens.remove(item);
            novosItens.add(new ItemCarrinho(produto, item.getQuantidade() + quantidade));
        } else {
            novosItens.add(new ItemCarrinho(produto, quantidade));
        }

        return new Carrinho(novosItens, this.cupomDesconto);
    }

    public Carrinho removerItem(Product produto) {
        List<ItemCarrinho> novosItens = new ArrayList<>();
        for (ItemCarrinho item : this.itens) {
            if (!item.getProduto().equals(produto)) {
                novosItens.add(item);
            }
        }
        return new Carrinho(novosItens, this.cupomDesconto);
    }

    public Carrinho aplicarCupom(BigDecimal porcentagem) {
        if (porcentagem.compareTo(BigDecimal.ZERO) < 0 || porcentagem.compareTo(new BigDecimal("30")) > 0) {
            throw new IllegalArgumentException("Cupom de desconto deve estar entre 0 e 30%.");
        }
        return new Carrinho(this.itens, porcentagem);
    }

    private Carrinho(List<ItemCarrinho> itens, BigDecimal porcentagemDesconto) {
        this.itens = new ArrayList<>(itens);
        // Calcula o valor do desconto com base no subtotal
        Dinheiro subtotal = getSubtotal();
        BigDecimal fatorDesconto = porcentagemDesconto.divide(new BigDecimal("100"));
        BigDecimal valorDesconto = subtotal.getValor().multiply(fatorDesconto)
                .setScale(2, RoundingMode.HALF_EVEN);
        this.cupomDesconto = new Dinheiro(valorDesconto, Moeda.BRL);
    }


    // --- MÉTODOS DE CONSULTA ---

    public List<ItemCarrinho> getItens() {
        // Retorna uma visão não modificável da lista para proteger o estado interno
        return Collections.unmodifiableList(itens);
    }

    public Dinheiro getSubtotal() {
        return itens.stream()
                .map(ItemCarrinho::getSubtotal)
                .reduce(new Dinheiro(BigDecimal.ZERO, Moeda.BRL), Dinheiro::adicionar);
    }

    public Dinheiro getDesconto() {
        return this.cupomDesconto;
    }

    public Dinheiro getTotal() {
        Dinheiro subtotal = getSubtotal();
        if (cupomDesconto.getValor().compareTo(BigDecimal.ZERO) > 0) {
            return subtotal.adicionar(cupomDesconto.multiplicar(-1)); // Simula subtração
        }
        return subtotal;
    }

    public void exibir() {
        System.out.println("====== ESTADO DO CARRINHO ======");
        if (itens.isEmpty()) {
            System.out.println("Carrinho está vazio.");
        } else {
            getItens().forEach(System.out::println);
        }
        System.out.println("--------------------------------");
        System.out.println("Subtotal: " + getSubtotal());
        if (getDesconto().getValor().compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("Desconto: -" + getDesconto());
        }
        System.out.println("TOTAL: " + getTotal());
        System.out.println("================================\n");
    }
}


class Atividade6 {
    public static void main(String[] args) {
        // 1. Setup - Criando produtos
        Product teclado = new Product("Teclado Mecânico RGB", new Dinheiro(new BigDecimal("350.00"), Moeda.BRL));
        Product mouse = new Product("Mouse Gamer Sem Fio", new Dinheiro(new BigDecimal("220.50"), Moeda.BRL));

        // 2. Inicia um carrinho vazio
        System.out.println(">>> Iniciando um carrinho de compras vazio.");
        Carrinho carrinho = new Carrinho();
        carrinho.exibir();

        // 3. Adiciona um item. A variável 'carrinho' é REATRIBUÍDA para a nova instância.
        System.out.println(">>> Adicionando 1x Teclado...");
        carrinho = carrinho.adicionarItem(teclado, 1);
        carrinho.exibir();

        // 4. Adiciona outro item
        System.out.println(">>> Adicionando 2x Mouse...");
        carrinho = carrinho.adicionarItem(mouse, 2);
        carrinho.exibir();

        // 5. Adiciona mais do mesmo item para testar a atualização de quantidade
        System.out.println(">>> Adicionando mais 1x Teclado...");
        carrinho = carrinho.adicionarItem(teclado, 1);
        carrinho.exibir();

        // 6. Aplica um cupom de desconto. Cria uma nova instância com o desconto aplicado.
        System.out.println(">>> Aplicando cupom de 10%...");
        Carrinho carrinhoComDesconto = carrinho.aplicarCupom(new BigDecimal("10"));
        carrinhoComDesconto.exibir();

        System.out.println(">>> Verificando que o carrinho original permaneceu inalterado:");
        carrinho.exibir();

        // 7. Tentando aplicar um cupom inválido
        try {
            System.out.println(">>> Tentando aplicar cupom inválido de 50%...");
            carrinho.aplicarCupom(new BigDecimal("50"));
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage() + "\n");
        }

        // 8. Removendo um item do carrinho com desconto
        System.out.println(">>> Removendo todos os mouses do carrinho com desconto...");
        carrinhoComDesconto = carrinhoComDesconto.removerItem(mouse);
        carrinhoComDesconto.exibir();
    }
}