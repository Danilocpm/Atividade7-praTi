import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;


class Funcionario {
    protected String nome;
    protected BigDecimal salario;

    public Funcionario(String nome, BigDecimal salario) {
        // Validação para garantir que o salário seja sempre um valor positivo.
        if (salario == null || salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O salário deve ser um valor positivo.");
        }
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }


    public BigDecimal calcularBonus() {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        // Retorna o nome da classe específica (Gerente, Desenvolvedor)
        return String.format("%s [Nome: %s, Salário: R$%.2f]",
                this.getClass().getSimpleName(), nome, salario);
    }
}


class Gerente extends Funcionario {

    public Gerente(String nome, BigDecimal salario) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, salario);
    }


    @Override
    public BigDecimal calcularBonus() {
        // Bônus = salario * 0.20
        return salario.multiply(new BigDecimal("0.20"));
    }
}


class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, BigDecimal salario) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, salario);
    }


    @Override
    public BigDecimal calcularBonus() {
        // Bônus = salario * 0.10
        return salario.multiply(new BigDecimal("0.10"));
    }
}



