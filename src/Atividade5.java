import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class Atividade5 {
    public static void main(String[] args) {
        // Coleção polimórfica de formas de pagamento, incluindo dados válidos e inválidos.
        List<FormaPagamento> formasDePagamento = new ArrayList<>();

        // Dados válidos
        formasDePagamento.add(new CartaoCredito("1111 2222 3333 4444", "A B da Silva"));
        formasDePagamento.add(new Boleto("1234.567890 12345.678901 23456.789012 3 45678901234567")); // 48 dígitos
        formasDePagamento.add(new Pix("meu-email@provedor.com"));

        // Dados inválidos para teste
        formasDePagamento.add(new CartaoCredito("1234", "Titular Curto")); // Número inválido
        formasDePagamento.add(new Boleto("12345")); // Código curto
        formasDePagamento.add(new Pix(" ")); // Chave vazia

        BigDecimal valorCompra = new BigDecimal("349.99");

        System.out.println("### SIMULANDO PAGAMENTOS ###\n");

        // Processando cada pagamento
        for (FormaPagamento metodo : formasDePagamento) {
            metodo.processarPagamento(valorCompra);
            System.out.println("-------------------------------------------------------");
        }
    }
}