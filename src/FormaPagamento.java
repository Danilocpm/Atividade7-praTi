import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


class PagamentoInvalidoException extends Exception {
    public PagamentoInvalidoException(String message) {
        super(message);
    }
}


abstract class FormaPagamento {


    public abstract void validarPagamento() throws PagamentoInvalidoException;


    public final void processarPagamento(BigDecimal valor) {
        try {
            System.out.printf("Iniciando processamento de R$%.2f com %s...\n", valor, this.getClass().getSimpleName());

            // 1. Etapa de validação (polimórfica)
            validarPagamento();
            System.out.println("=> Validação bem-sucedida.");

            // 2. Etapa de processamento (lógica comum)
            System.out.printf("=> Pagamento de R$%.2f processado com sucesso!\n", valor);

        } catch (PagamentoInvalidoException e) {
            System.err.println("=> ERRO DE VALIDAÇÃO: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("=> ERRO INESPERADO: " + e.getMessage());
        }
    }
}


class CartaoCredito extends FormaPagamento {
    private final String numeroCartao;
    private final String nomeTitular;

    public CartaoCredito(String numeroCartao, String nomeTitular) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando cartão de crédito...");
        if (numeroCartao == null || numeroCartao.replaceAll("[^0-9]", "").length() != 16) {
            throw new PagamentoInvalidoException("Número do cartão de crédito inválido.");
        }
        if (nomeTitular == null || nomeTitular.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Nome do titular não pode ser vazio.");
        }
    }
}


class Boleto extends FormaPagamento {
    private final String codigoBarras;

    public Boleto(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando boleto bancário...");
        if (codigoBarras == null || codigoBarras.replaceAll("[^0-9]", "").length() != 48) {
            throw new PagamentoInvalidoException("Código de barras do boleto deve conter 48 dígitos numéricos.");
        }
    }
}


class Pix extends FormaPagamento {
    private final String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando chave Pix...");
        if (chavePix == null || chavePix.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Chave Pix não pode ser nula ou vazia.");
        }
        // Uma validação real seria mais complexa (verificar se é CPF, CNPJ, e-mail, etc.)
    }
}
