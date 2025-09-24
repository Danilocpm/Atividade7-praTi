import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

class Atividade3 {
    public static void main(String[] args) {
        // 1. Criando uma coleção do tipo da classe base (Funcionario)
        List<Funcionario> funcionarios = new ArrayList<>();

        System.out.println("--- Cadastrando Funcionários ---");

        // Adicionando instâncias de Gerente e Desenvolvedor
        funcionarios.add(new Gerente("Carlos Andrade", new BigDecimal("15000.00")));
        funcionarios.add(new Desenvolvedor("Juliana Reis", new BigDecimal("9800.50")));
        funcionarios.add(new Desenvolvedor("Lucas Martins", new BigDecimal("8200.00")));
        funcionarios.add(new Gerente("Fernanda Oliveira", new BigDecimal("16500.75")));

        System.out.println("Funcionários cadastrados com sucesso!\n");

        // 2. Iterando sobre a lista e calculando o bônus de cada um
        System.out.println("--- Calculando Bônus (Demonstração de Polimorfismo) ---");
        for (Funcionario f : funcionarios) {
            BigDecimal bonus = f.calcularBonus().setScale(2, RoundingMode.HALF_UP);
            System.out.printf("Funcionário: %s - Bônus: R$%.2f\n", f.toString(), bonus);
        }

        // 3. Demonstrando a validação do salário
        System.out.println("\n--- Testando a Validação de Salário ---");
        try {
            System.out.println("Tentando criar um funcionário com salário negativo...");
            Funcionario invalido = new Desenvolvedor("Invalido", new BigDecimal("-100"));
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }
    }
}