import java.util.List;
import java.util.Optional;

public interface IRepository<T extends Identificavel<ID>, ID> {

    /**
     * Salva ou atualiza uma entidade no repositório.
     */
    T salvar(T entidade);

    /**
     * Busca uma entidade pelo seu ID.
     * @return um Optional contendo a entidade se encontrada, ou um Optional vazio.
     */
    Optional<T> buscarPorId(ID id);

    /**
     * Lista todas as entidades do repositório.
     * @return uma lista imutável com todas as entidades.
     */
    List<T> listarTodos();

    /**
     * Remove uma entidade pelo seu ID.
     * @throws EntidadeNaoEncontradaException se o ID não for encontrado.
     */
    void remover(ID id);
}
