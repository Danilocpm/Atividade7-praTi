import java.util.List;
import java.util.Optional;

class Atividade7 {
    public static void main(String[] args) {
        System.out.println("--- Gerenciando Produtos ---");

        // 1. Criar um repositório para Produtos
        IRepository<Produto, Long> produtoRepository = new InMemoryRepository<>();

        // 2. Salvar produtos
        produtoRepository.salvar(new Produto(1L, "Notebook Gamer", 7500.00, 10));
        produtoRepository.salvar(new Produto(2L, "Mouse Sem Fio", 150.00, 30));
        produtoRepository.salvar(new Produto(3L, "Teclado Mecânico", 450.00, 15));

        // 3. Listar todos os produtos
        System.out.println("\nListando todos os produtos:");
        List<Produto> todosProdutos = produtoRepository.listarTodos();
        todosProdutos.forEach(System.out::println);

        // Tentativa de modificar a lista (irá falhar, provando a imutabilidade)
        try {
            todosProdutos.add(new Produto(99L, "Produto Intruso", 1.0, 1));
        } catch (UnsupportedOperationException e) {
            System.out.println("\nTentativa de modificar a lista falhou como esperado: " + e.getMessage());
        }

        // 4. Buscar um produto por ID
        System.out.println("\nBuscando produto com ID 2:");
        Optional<Produto> produtoOpt = produtoRepository.buscarPorId(2L);
        produtoOpt.ifPresent(p -> System.out.println("Encontrado: " + p));

        System.out.println("\nBuscando produto com ID 99 (inexistente):");
        Optional<Produto> produtoNaoExistenteOpt = produtoRepository.buscarPorId(99L);
        System.out.println("Produto encontrado? " + produtoNaoExistenteOpt.isPresent());

        // 5. Remover um produto
        System.out.println("\nRemovendo produto com ID 3...");
        produtoRepository.remover(3L);
        System.out.println("Produtos após remoção:");
        produtoRepository.listarTodos().forEach(System.out::println);

        // 6. Tentar remover um ID inexistente (irá lançar a exceção)
        System.out.println("\nTentando remover produto com ID 50 (inexistente)...");
        try {
            produtoRepository.remover(50L);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Exceção capturada como esperado: " + e.getMessage());
        }


    }
}