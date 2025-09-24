import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {

    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public T salvar(T entidade) {
        // O método put já lida com inserção e atualização.
        storage.put(entidade.getId(), entidade);
        return entidade;
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        // Optional.ofNullable cria um Optional vazio se o valor for nulo.
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> listarTodos() {
        // Retorna uma CÓPIA IMUTÁVEL da lista de valores do mapa.
        // Isso impede que o código externo modifique o estado interno do repositório.
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }

    @Override
    public void remover(ID id) {
        // Verifica se a chave existe antes de tentar remover.
        if (!storage.containsKey(id)) {
            throw new EntidadeNaoEncontradaException("Entidade com ID '" + id + "' não encontrada para remoção.");
        }
        storage.remove(id);
    }
}
