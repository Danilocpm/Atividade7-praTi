class Atividade1and2 {
    public static void main(String[] args) {
        System.out.println("### INÍCIO DA DEMONSTRAÇÃO COMPLETA ###");


        System.out.println("\n--- 1. Testes de Criação e Atribuições Válidas ---");
        Produto produto = new Produto(1L, "Laptop Gamer", 5000.00, 20);
        System.out.println("Produto criado com sucesso: " + produto);
        produto.setPreco(4900.50);
        produto.setQuantidadeEmEstoque(18);
        System.out.println("Valores alterados com sucesso: " + produto);


        System.out.println("\n--- 2. Testes de Atribuições Inválidas (Setters) ---");

        try {
            System.out.println("\nTentando atribuir nome nulo...");
            produto.setNome(null);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }

        try {
            System.out.println("Tentando atribuir preço negativo...");
            produto.setPreco(-1.0);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }

        try {
            System.out.println("Tentando atribuir estoque negativo...");
            produto.setQuantidadeEmEstoque(-5);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }


        System.out.println("\n--- 3. Teste de Criação Inválida (Construtor) ---");
        try {
            System.out.println("\nTentando criar produto com nome vazio...");
            new Produto(2L,"  ", 200.0, 10);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }


        System.out.println("\n--- 4. Testes de Aplicação de Desconto ---");
        System.out.println("\nEstado do produto antes do desconto: " + produto);

        // Desconto Válido
        try {
            System.out.println("Aplicando desconto válido de 20%...");
            produto.aplicarDesconto(20);
            System.out.println("Produto após desconto de 20%: " + produto);
        } catch (IllegalArgumentException e) {
            System.err.println("ERRO INESPERADO: " + e.getMessage());
        }

        // Desconto Inválido (maior que 50)
        try {
            System.out.println("\nTentando aplicar desconto inválido de 70%...");
            produto.aplicarDesconto(70);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }

        // Desconto Inválido (negativo)
        try {
            System.out.println("Tentando aplicar desconto inválido de -5%...");
            produto.aplicarDesconto(-5);
        } catch (IllegalArgumentException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }


        System.out.println("\n--- 5. Estado Final do Objeto ---");
        System.out.println("O objeto 'produto' permaneceu consistente após todas as tentativas de alteração inválida:");
        System.out.println(produto);

        System.out.println("\n### FIM DA DEMONSTRAÇÃO ###");
    }
}