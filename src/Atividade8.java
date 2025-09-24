import java.math.BigDecimal;
import java.util.function.Function;

// Interface Strategy
@FunctionalInterface
interface CalculadoraFrete {
    BigDecimal calcular(Pedido pedido);
}

// Pedido com estratégia injetada
class Pedido {
    private String cepDestino;
    private BigDecimal valorTotal;
    private CalculadoraFrete estrategiaFrete;

    public Pedido(String cepDestino, BigDecimal valorTotal, CalculadoraFrete estrategiaFrete) {
        validarCep(cepDestino);
        this.cepDestino = cepDestino;
        this.valorTotal = valorTotal;
        this.estrategiaFrete = estrategiaFrete;
    }

    public BigDecimal calcularFrete() {
        return estrategiaFrete.calcular(this);
    }

    public void setEstrategiaFrete(CalculadoraFrete estrategiaFrete) {
        this.estrategiaFrete = estrategiaFrete;
    }

    public String getCepDestino() {
        return cepDestino;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    private void validarCep(String cep) {
        if (cep == null || !cep.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido: " + cep);
        }
    }
}

// Estratégias concretas
class FreteSedex implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        return new BigDecimal("30.00");
    }
}

class FretePac implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        return new BigDecimal("15.00");
    }
}

class RetiradaNaLoja implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        return BigDecimal.ZERO;
    }
}

// Demonstração
class Atividade8 {
    public static void main(String[] args) {
        // Pedido inicial com Sedex
        Pedido pedido = new Pedido("12345678", new BigDecimal("200.00"), new FreteSedex());
        System.out.println("Frete (Sedex): R$ " + pedido.calcularFrete());

        // Troca para PAC
        pedido.setEstrategiaFrete(new FretePac());
        System.out.println("Frete (PAC): R$ " + pedido.calcularFrete());

        // Troca para Retirada na Loja
        pedido.setEstrategiaFrete(new RetiradaNaLoja());
        System.out.println("Frete (Retirada na Loja): R$ " + pedido.calcularFrete());

        // Estratégia promocional via lambda (frete grátis acima de 150)
        pedido.setEstrategiaFrete(p -> p.getValorTotal().compareTo(new BigDecimal("150")) > 0
                ? BigDecimal.ZERO
                : new BigDecimal("20.00"));
        System.out.println("Frete (Promoção): R$ " + pedido.calcularFrete());
    }
}

